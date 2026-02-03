package ru.itis.oris.service.impl;

import ru.itis.oris.entity.FileInfo;
import ru.itis.oris.repository.impl.FileInfoRepository;
import ru.itis.oris.service.FileService;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.UUID;

public class FileServiceImpl implements FileService {
    private static final String STORAGE_FOLDER = "C://storage/";

    private final FileInfoRepository fileInfoRepository;

    public FileServiceImpl(FileInfoRepository fileInfoRepository) {
        this.fileInfoRepository = fileInfoRepository;
    }

    @Override
    public String uploadFileToStorage(InputStream file, String originalFileName, String contentType, long size) {
        String storageFileName = UUID.randomUUID().toString();
        FileInfo fileInfo = FileInfo.builder()
                .originalFileName(originalFileName)
                .storageFileName(storageFileName)
                .type(contentType)
                .size(size)
                .build();
        fileInfoRepository.save(fileInfo);
        try {
            Files.copy(file, Paths.get(STORAGE_FOLDER + storageFileName + "." + contentType.split("/")[1]));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return storageFileName;
    }

    @Override
    public void loadFileFromStorage(String storageFileName, OutputStream outputStream) {
        Optional<FileInfo> optionalFileInfo = getFileInfo(storageFileName);
        optionalFileInfo.ifPresent(fileInfo -> {
            try {
                File file = new File(STORAGE_FOLDER + fileInfo.getStorageFileName() + "." + fileInfo.getType().split("/")[1]);
                Files.copy(file.toPath(), outputStream);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    @Override
    public Optional<FileInfo> getFileInfo(String storageFileName) {
        return fileInfoRepository.findById(storageFileName);
    }
}
