package ru.itis.oris.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ru.itis.oris.dto.ProfileDto;
import ru.itis.oris.dto.UserDto;
import ru.itis.oris.service.ProfileService;
import ru.itis.oris.service.UserService;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

import static ru.itis.oris.constants.Constants.USER_ID;

@WebServlet(name = "profileServlet", value = "/profile")
public class ProfileServlet extends HttpServlet {
    private ProfileService profileService;
    private UserService userService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext context = config.getServletContext();

        profileService = (ProfileService) context.getAttribute("profileService");
        userService = (UserService) context.getAttribute("userService");

        super.init(config);

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Long userId = (Long) session.getAttribute(USER_ID);
        Optional<ProfileDto> profileDto = profileService.findProfileByUserId(userId);
        Optional<UserDto> userDto = userService.findUserById(userId);

        userDto.ifPresent(value -> request.setAttribute("phoneNumber", value.getPhoneNumber()));
        profileDto.ifPresent(value -> {
            request.setAttribute("id", value.getId());
            request.setAttribute("firstName", value.getFirstName());
            request.setAttribute("lastName", value.getLastName());
            request.setAttribute("birthDate", value.getBirthDate());
            request.setAttribute("email", value.getEmail());
        });

        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Long userId = (Long) session.getAttribute(USER_ID);

        userService.updateUser(UserDto.builder()
                .id(userId)
                .phoneNumber(request.getParameter("phoneNumber"))
                .password(request.getParameter("password"))
                .build());

        ProfileDto profileDto = ProfileDto.builder()
                .id(Long.valueOf(request.getParameter("id")))
                .firstName(request.getParameter("firstName"))
                .lastName(request.getParameter("lastName"))
                .birthDate(LocalDate.parse(request.getParameter("birthDate")))
                .email(request.getParameter("email"))
                .build();
        profileService.updateProfile(profileDto, userId);

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long profileId = Long.valueOf(request.getParameter("id"));
        profileService.deleteProfileById(profileId);
        request.getRequestDispatcher("/index").forward(request, response);
    }
}
