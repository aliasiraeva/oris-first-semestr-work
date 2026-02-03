package ru.itis.oris.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import ru.itis.oris.config.DataSource;
import ru.itis.oris.config.JdbcTemplate;
import ru.itis.oris.repository.impl.*;
import ru.itis.oris.service.*;
import ru.itis.oris.service.impl.*;


@WebListener
public class ContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        /*Properties properties = new Properties();
        try {
            properties.load(Thread.currentThread()
                    .getContextClassLoader()
                    .getResourceAsStream("application.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }*/
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.findAndRegisterModules();

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        DataSource dataSource = new DataSource();
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

        UserRepository userRepository = new UserRepository(jdbcTemplate);
        SessionRepository sessionRepository = new SessionRepository(jdbcTemplate);
        ProfileRepository profileRepository = new ProfileRepository(jdbcTemplate);
        RoomRepository roomRepository = new RoomRepository(jdbcTemplate);
        BookingRepository bookingRepository = new BookingRepository(jdbcTemplate);
        FileInfoRepository fileInfoRepository = new FileInfoRepository(jdbcTemplate);

        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

        UserService userService = new UserServiceImpl(userRepository, bCryptPasswordEncoder);
        SessionService sessionService = new SessionServiceImpl(sessionRepository, userService);
        ProfileService profileService = new ProfileServiceImpl(profileRepository);
        RoomService roomService = new RoomServiceImpl(roomRepository);
        BookingService bookingService = new BookingServiceImpl(bookingRepository, roomService);
        FileService fileService = new FileServiceImpl(fileInfoRepository);

        ServletContext servletContext = sce.getServletContext();
        servletContext.setAttribute("objectMapper", objectMapper);
        servletContext.setAttribute("userService", userService);
        servletContext.setAttribute("sessionService", sessionService);
        servletContext.setAttribute("profileService", profileService);
        servletContext.setAttribute("bookingService", bookingService);
        servletContext.setAttribute("fileService", fileService);

    }
}
