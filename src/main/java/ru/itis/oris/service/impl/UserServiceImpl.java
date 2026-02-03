package ru.itis.oris.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import ru.itis.oris.dto.UserDto;
import ru.itis.oris.entity.User;
import ru.itis.oris.mapper.UserMapper;
import ru.itis.oris.model.AuthorizationResult;
import ru.itis.oris.repository.impl.UserRepository;
import ru.itis.oris.service.UserService;

import java.util.Optional;

@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;


    @Override
    public Optional<UserDto> findUserById(Long id) {
        return userRepository.findById(id)
                .map(UserMapper::mapToUserDto);
    }

    @Override
    public Optional<UserDto> findUserByPhoneNumber(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber)
                .map(UserMapper::mapToUserDto);
    }

    @Override
    public Optional<UserDto> saveUser(UserDto userDto) {
        Optional<User> existUser = userRepository.findByPhoneNumber(userDto.getPhoneNumber());
        if (existUser.isPresent()) {
            System.out.println("Ошибка регистрации: пользователь с указанным номером телефона уже существует");
            return Optional.empty();
        }
        String passwordHash = bCryptPasswordEncoder.encode(userDto.getPassword());
        userRepository.save(User.builder()
                .phoneNumber(userDto.getPhoneNumber())
                .password(passwordHash)
                .build());
        return userRepository.findByPhoneNumber(userDto.getPhoneNumber())
                .map(UserMapper::mapToUserDto);
    }

    @Override
    public void updateUser(UserDto userDto) {
        String passwordHash = bCryptPasswordEncoder.encode(userDto.getPassword());
        userRepository.update(User.builder()
                .id(userDto.getId())
                .phoneNumber(userDto.getPhoneNumber())
                .password(passwordHash)
                .build());
    }

    @Override
    public AuthorizationResult getAuthorization(String phoneNumber, String password) {
        Optional<User> user = userRepository.findByPhoneNumber(phoneNumber);
        if (user.isPresent()) {
            String passwordHash = user.get().getPassword();
            return AuthorizationResult.builder()
                    .isSuccessful(bCryptPasswordEncoder.matches(password, passwordHash))
                    .userId(user.get().getId())
                    .build();
        }
        return AuthorizationResult.builder()
                .isSuccessful(false)
                .build();
    }
}
