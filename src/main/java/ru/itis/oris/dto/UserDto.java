package ru.itis.oris.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserDto {
    private Long id;
    private String phoneNumber;
    private String password;
}
