package ru.itis.oris.service.impl;

import jakarta.servlet.http.Cookie;
import ru.itis.oris.entity.Session;
import ru.itis.oris.entity.User;
import ru.itis.oris.mapper.UserMapper;
import ru.itis.oris.repository.impl.SessionRepository;
import ru.itis.oris.service.SessionService;
import ru.itis.oris.service.UserService;

import java.util.Arrays;
import java.util.Optional;

import static ru.itis.oris.constants.Constants.SESSION_TOKEN_ATTR;

public class SessionServiceImpl implements SessionService {
    private final SessionRepository sessionRepository;
    private final UserService userService;

    public SessionServiceImpl(SessionRepository sessionRepository, UserService userService) {
        this.sessionRepository = sessionRepository;
        this.userService = userService;
    }

    @Override
    public Optional<Session> findSessionByCookie(Cookie[] cookies) {
        Optional<String> sessionToken = Arrays.stream(cookies)
                .filter(cookie -> cookie.getName().equals(SESSION_TOKEN_ATTR))
                .map(Cookie::getValue)
                .findAny();
        if (sessionToken.isPresent()) {
            return findSessionByToken(sessionToken.get());
        }
        return Optional.empty();
    }

    @Override
    public Optional<Session> findSessionByToken(String token) {
        return sessionRepository.findByToken(token);
    }

    @Override
    public void saveSession(String phoneNumber, String token) {
        Optional<User> optionalUser = userService.findUserByPhoneNumber(phoneNumber)
                .map(UserMapper::mapToUser);

        if (optionalUser.isEmpty()) {
            throw new IllegalArgumentException("Некорректное имя пользователя");
        }
        User user = optionalUser.get();
        sessionRepository.save(Session.builder()
                .userId(user.getId())
                .token(token)
                .build());
    }

    @Override
    public void deleteSessionByToken(String token) {
        sessionRepository.deleteByToken(token);
    }
}
