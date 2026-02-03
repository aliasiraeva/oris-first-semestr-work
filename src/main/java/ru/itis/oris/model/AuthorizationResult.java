package ru.itis.oris.model;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class AuthorizationResult {
    private Boolean isSuccessful;
    private Long userId;
}
