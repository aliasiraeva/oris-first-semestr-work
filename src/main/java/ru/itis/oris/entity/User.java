package ru.itis.oris.entity;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class User {
    private Long id;
    private String phoneNumber;
    private String password;
}
