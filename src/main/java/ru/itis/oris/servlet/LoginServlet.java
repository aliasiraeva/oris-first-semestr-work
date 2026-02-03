package ru.itis.oris.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ru.itis.oris.model.AuthorizationResult;
import ru.itis.oris.service.SessionService;
import ru.itis.oris.service.UserService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

import static ru.itis.oris.constants.Constants.*;


@WebServlet(name = "login", value = "/login")
public class LoginServlet extends HttpServlet {

    private UserService userService;
    private SessionService sessionService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();

        userService = (UserService) servletContext.getAttribute("userService");
        sessionService = (SessionService) servletContext.getAttribute("sessionService");

        super.init(config);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String phoneNumber = request.getParameter("phoneNumber");
        String password = request.getParameter("password");
        boolean rememberUser = "ON".equalsIgnoreCase(request.getParameter("rememberUser"));

        if (phoneNumber == null || password == null) {
            request.getRequestDispatcher("/login").forward(request, response);
        }

        AuthorizationResult authorizationResult = userService.getAuthorization(phoneNumber, password);
        if (authorizationResult.getIsSuccessful()) {
            String sessionToken = UUID.randomUUID().toString();

            HttpSession session = request.getSession();
            session.setAttribute(USER_AUTHORISED_ATTR, true);
            session.setAttribute(SESSION_TOKEN_ATTR, sessionToken);
            session.setAttribute(USER_ID, authorizationResult.getUserId());

            sessionService.saveSession(phoneNumber, sessionToken);
            System.out.println(LocalDateTime.now() + " Успешная авторизация." +
                    " Токен: " + sessionToken +
                    " Пользователь: " + authorizationResult.getUserId());

            if (rememberUser) {
                Cookie cookie = new Cookie(SESSION_TOKEN_ATTR, sessionToken);
                response.addCookie(cookie);
            }

            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } else {
            System.out.println(LocalDateTime.now() + " Ошибка авторизации");

            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

}
