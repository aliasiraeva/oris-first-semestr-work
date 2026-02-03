package ru.itis.oris.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.oris.dto.ProfileDto;
import ru.itis.oris.dto.UserDto;
import ru.itis.oris.service.ProfileService;
import ru.itis.oris.service.UserService;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;


@WebServlet(name = "registration", value = "/registration")
public class RegistrationServlet extends HttpServlet {

    private UserService userService;
    private ProfileService profileService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext servletContext = config.getServletContext();

        userService = (UserService) servletContext.getAttribute("userService");
        profileService = (ProfileService) servletContext.getAttribute("profileService");

        super.init(config);
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/registration.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String phoneNumber = request.getParameter("phoneNumber");
        String password = request.getParameter("password");

        Optional<UserDto> savedUser = userService.saveUser(UserDto.builder()
                .phoneNumber(phoneNumber)
                .password(password)
                .build());

        if (savedUser.isPresent()) {
            ProfileDto profileDto = ProfileDto.builder()
                    .firstName(request.getParameter("firstName"))
                    .lastName(request.getParameter("lastName"))
                    .birthDate(LocalDate.parse(request.getParameter("birthDate")))
                    .email(request.getParameter("email"))
                    .build();

            profileService.saveProfile(profileDto, savedUser.get().getId());

            request.getRequestDispatcher("/login").forward(request, response);
        } else {
            request.getRequestDispatcher("/error").forward(request, response);
        }
    }
}
