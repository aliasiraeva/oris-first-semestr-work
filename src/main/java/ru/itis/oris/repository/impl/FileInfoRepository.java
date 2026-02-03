package ru.itis.oris.repository.impl;

import ru.itis.oris.config.JdbcTemplate;
import ru.itis.oris.entity.FileInfo;
import ru.itis.oris.mapper.impl.FileInfoRowMapper;
import ru.itis.oris.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public class FileInfoRepository implements CrudRepository<FileInfo, String> {
    private static final String FIND_ALL_SQL = "select * from file_info";
    private static final String FIND_BY_ID_SQL = "select * from file_info where storage_file_name = ?";
    private static final String SAVE_SQL = "insert into file_info (storage_file_name, original_file_name, type, size) values (?, ?, ?, ?)";
    private static final String UPDATE_SQL = "update file_info set original_file_name = ?, type = ?, size = ? where storage_file_name = ?";
    private static final String DELETE_BY_ID_SQL = "delete from file_info where storage_file_name = ?";

    private final FileInfoRowMapper rowMapper = new FileInfoRowMapper();
    private final JdbcTemplate jdbcTemplate;

    public FileInfoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<FileInfo> findAll() {
        return jdbcTemplate.execute(FIND_ALL_SQL, rowMapper);
    }

    @Override
    public Optional<FileInfo> findById(String storageFileName) {
        List<FileInfo> files = jdbcTemplate.execute(FIND_BY_ID_SQL, rowMapper, storageFileName);
        if (files.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + files.size());
        }
        return files.stream().findAny();
    }

    @Override
    public void save(FileInfo fileInfo) {
        jdbcTemplate.update(SAVE_SQL, fileInfo.getStorageFileName(), fileInfo.getOriginalFileName(), fileInfo.getType(), fileInfo.getSize());
    }

    @Override
    public void update(FileInfo fileInfo) {
        jdbcTemplate.update(UPDATE_SQL, fileInfo.getOriginalFileName(), fileInfo.getType(), fileInfo.getSize(), fileInfo.getStorageFileName());
    }

    @Override
    public void deleteById(String storageFileName) {
        jdbcTemplate.update(DELETE_BY_ID_SQL, storageFileName);
    }
}
