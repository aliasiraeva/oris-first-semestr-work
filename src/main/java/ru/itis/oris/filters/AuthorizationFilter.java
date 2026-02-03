package ru.itis.oris.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ru.itis.oris.entity.Session;
import ru.itis.oris.service.SessionService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;

import static ru.itis.oris.constants.Constants.*;


@WebFilter("/*")
public class AuthorizationFilter extends HttpFilter {

    private static final Set<String> ALLOWED_URLS = Set.of("/index", "/login", "/registration", "/error", "/style.css");

    private SessionService sessionService;


    @Override
    public void init(FilterConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();

        sessionService = (SessionService) servletContext.getAttribute("sessionService");

        super.init(config);
    }


    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        String url = request.getRequestURI().substring(request.getContextPath().length()).replaceAll("[/]+$", "");
        if (url.isBlank() || ALLOWED_URLS.contains(url)) {
            super.doFilter(request, response, chain);
        } else {
            HttpSession session = request.getSession();
            Boolean isAuthorised = (Boolean) session.getAttribute(USER_AUTHORISED_ATTR);
            if (Boolean.TRUE.equals(isAuthorised)) {
                super.doFilter(request, response, chain);
            } else {
                Optional<Session> savedSession = sessionService.findSessionByCookie(request.getCookies());
                if (savedSession.isPresent()) {
                    System.out.println(LocalDateTime.now() + " Сессия восстановлена из куки." +
                            " Токен: " + savedSession.get().getToken() +
                            " Пользователь: " + savedSession.get().getUserId());

                    request.setAttribute(USER_AUTHORISED_ATTR, true);
                    session.setAttribute(SESSION_TOKEN_ATTR, savedSession.get().getToken());
                    session.setAttribute(USER_ID, savedSession.get().getUserId());

                    super.doFilter(request, response, chain);
                } else {
                    System.out.println(LocalDateTime.now() + " Не авторизованный запрос: " + url);

                    request.getRequestDispatcher("/login").forward(request, response);
                }
            }
        }
    }


}
