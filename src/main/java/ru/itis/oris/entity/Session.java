package ru.itis.oris.entity;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class Session {
    private Long id;
    private Long userId;
    private String token;
}
