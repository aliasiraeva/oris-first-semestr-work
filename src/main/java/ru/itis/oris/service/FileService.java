package ru.itis.oris.service;

import ru.itis.oris.entity.FileInfo;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Optional;

public interface FileService {
    String uploadFileToStorage(InputStream file, String originalFileName, String contentType, long size);
    void loadFileFromStorage(String storageFileName, OutputStream outputStream);
    Optional<FileInfo> getFileInfo(String storageFileName);
}
