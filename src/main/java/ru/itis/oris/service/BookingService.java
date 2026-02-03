package ru.itis.oris.service;

import ru.itis.oris.dto.BookingDto;
import ru.itis.oris.dto.BookingResultDto;

public interface BookingService {
    BookingResultDto reserveRoom(BookingDto bookingDto, Long userId);
}
