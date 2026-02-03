package ru.itis.oris.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ru.itis.oris.dto.BookingDto;
import ru.itis.oris.dto.BookingResultDto;
import ru.itis.oris.service.BookingService;
import ru.itis.oris.service.FileService;

import java.io.IOException;
import java.time.LocalDate;

import static ru.itis.oris.constants.Constants.USER_ID;

@WebServlet(name = "bookingServlet", value = "/booking")
@MultipartConfig
public class BookingServlet extends HttpServlet {
    private BookingService bookingService;
    private FileService fileService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        ServletContext context  = config.getServletContext();
        bookingService = (BookingService) context.getAttribute("bookingService");
        fileService = (FileService) context.getAttribute("filesService");
        super.init(config);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/booking.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Part passportFile = request.getPart("passportFile");
        String passportFileName = fileService.uploadFileToStorage(passportFile.getInputStream(),
                passportFile.getSubmittedFileName(), passportFile.getContentType(), passportFile.getSize());

        BookingDto bookingDto = BookingDto.builder()
                .petName(request.getParameter("petName"))
                .petCategory(request.getParameter("petCategory"))
                .isSpayed(Boolean.valueOf(request.getParameter("isSpayed")))
                .petPassport(passportFileName)
                .additionalInfo(request.getParameter("additionalInfo"))
                .bookingStart(LocalDate.parse(request.getParameter("bookingStart")))
                .bookingEnd(LocalDate.parse(request.getParameter("bookingEnd")))
                .build();
        HttpSession session = request.getSession();
        Long userId = (Long) session.getAttribute(USER_ID);

        BookingResultDto result = bookingService.reserveRoom(bookingDto, userId);
        if (result.getIsSuccessful()) {
            request.setAttribute("bookingResult", result);
            request.getRequestDispatcher("/successfulBooking.jsp").forward(request, response);
        }
        request.getRequestDispatcher("/failedBooking.jsp").forward(request, response);
    }
}
