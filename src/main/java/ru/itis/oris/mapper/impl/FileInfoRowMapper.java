package ru.itis.oris.mapper.impl;

import ru.itis.oris.entity.FileInfo;
import ru.itis.oris.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FileInfoRowMapper implements RowMapper<FileInfo> {
    @Override
    public List<FileInfo> mapRow(ResultSet resultSet) throws SQLException {
        List<FileInfo> files = new ArrayList<>();
        while (resultSet.next()) {
            files.add(FileInfo.builder()
                    .storageFileName(resultSet.getString("storage_file_name"))
                    .originalFileName(resultSet.getString("original_file_name"))
                    .type(resultSet.getString("type"))
                    .size(resultSet.getLong("size"))
                    .build());
        }
        return files;
    }
}
