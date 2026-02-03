package ru.itis.oris.entity;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FileInfo {
    private String storageFileName;
    private String originalFileName;
    private String type;
    private long size;
}
