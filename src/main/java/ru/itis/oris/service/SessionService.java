package ru.itis.oris.service;

import jakarta.servlet.http.Cookie;
import ru.itis.oris.entity.Session;

import java.util.Optional;

public interface SessionService {

    Optional<Session> findSessionByCookie(Cookie[] cookies);

    Optional<Session> findSessionByToken(String token);

    void saveSession(String phoneNumber, String token);

    void deleteSessionByToken(String token);

}
