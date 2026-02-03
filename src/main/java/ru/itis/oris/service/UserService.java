package ru.itis.oris.service;

import ru.itis.oris.dto.UserDto;
import ru.itis.oris.model.AuthorizationResult;

import java.util.Optional;

public interface UserService {

    Optional<UserDto> findUserById(Long id);

    Optional<UserDto> findUserByPhoneNumber(String phoneNumber);

    Optional<UserDto> saveUser(UserDto userDto);

    void updateUser(UserDto userDto);

    AuthorizationResult getAuthorization(String phoneNumber, String password);
}
