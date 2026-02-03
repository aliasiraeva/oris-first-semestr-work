package ru.itis.oris.service;

import ru.itis.oris.dto.BookingDto;
import ru.itis.oris.entity.Room;

import java.util.List;

public interface RoomService {
    List<Room> findSuitableRooms(BookingDto bookingDto);
}
