package ru.itis.oris.service.impl;

import ru.itis.oris.dto.BookingDto;
import ru.itis.oris.entity.Room;
import ru.itis.oris.repository.impl.RoomRepository;
import ru.itis.oris.service.RoomService;

import java.util.List;

public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public List<Room> findSuitableRooms(BookingDto bookingDto) {
        List<Room> allRooms = roomRepository.findAll();
        return allRooms.stream()
                .filter(room -> room.getTerms().equalsIgnoreCase(bookingDto.getPetCategory()))
                .toList();
    }
}
