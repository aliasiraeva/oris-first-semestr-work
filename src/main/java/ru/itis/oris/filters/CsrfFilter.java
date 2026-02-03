package ru.itis.oris.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;


@WebFilter("/*")
public class CsrfFilter extends HttpFilter {
    private static final Set<String> ALLOWED_URLS = Set.of("/index", "/login", "/registration");

    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        String url = request.getRequestURI().substring(request.getContextPath().length()).replaceAll("[/]+$", "");
        if (url.isBlank() || ALLOWED_URLS.contains(url)) {

            super.doFilter(request, response, chain);
        } else {

            HttpSession session = request.getSession();

            if (request.getMethod().equals("GET")) {

                String csrfToken = UUID.randomUUID().toString();

                session.setAttribute("csrfToken", csrfToken);
                request.setAttribute("csrfToken", csrfToken);

                chain.doFilter(request, response);

            } else if (request.getMethod().equals("POST")) {

                String expectedCsrfToken = (String) session.getAttribute("csrfToken");
                String actualCsrfToken = request.getParameter("csrfToken");

                if (expectedCsrfToken.equals(actualCsrfToken)) {

                    chain.doFilter(request, response);
                } else {

                    System.out.println(LocalDateTime.now() + " Csrf not match for POST " + url +
                            " session token: " + expectedCsrfToken + " request token: " + actualCsrfToken);
                    response.setStatus(403);
                    response.getWriter().println("Csrf not match");
                }
            } else {

                chain.doFilter(request, response);
            }
        }
    }
}
