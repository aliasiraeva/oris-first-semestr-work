package ru.itis.oris.service.impl;

import ru.itis.oris.dto.BookingDto;
import ru.itis.oris.dto.BookingResultDto;
import ru.itis.oris.entity.Booking;
import ru.itis.oris.entity.Room;
import ru.itis.oris.repository.impl.BookingRepository;
import ru.itis.oris.service.BookingService;
import ru.itis.oris.service.RoomService;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

public class BookingServiceImpl implements BookingService {
    private static final Integer DEFAULT_PRICE = 500;

    private final BookingRepository bookingRepository;
    private final RoomService roomService;

    public BookingServiceImpl(BookingRepository bookingRepository, RoomService roomService) {
        this.bookingRepository = bookingRepository;
        this.roomService = roomService;
    }

    @Override
    public BookingResultDto reserveRoom(BookingDto bookingDto, Long userId) {
        List<Room> rooms = roomService.findSuitableRooms(bookingDto);
        Optional<Room> freeRoom = rooms.stream()
                .filter(room -> isFreeForBooking(room, bookingDto.getBookingStart(), bookingDto.getBookingEnd()))
                .findFirst();
        if (freeRoom.isPresent()) {
            BookingResultDto resultDto = BookingResultDto.builder()
                    .isSuccessful(true)
                    .roomId(freeRoom.get().getId())
                    .roomName(freeRoom.get().getName())
                    .price(calculatePrice(bookingDto))
                    .build();
            save(bookingDto, resultDto, userId);
            return resultDto;
        }
        return BookingResultDto.builder()
                .isSuccessful(false)
                .build();
    }

    private void save(BookingDto bookingDto, BookingResultDto resultDto, Long userId) {
        Booking bookingEntity = Booking.builder()
                .userId(userId)
                .petName(bookingDto.getPetName())
                .petCategory(bookingDto.getPetCategory())
                .isSpayed(bookingDto.getIsSpayed())
                .petPassport(bookingDto.getPetPassport())
                .additionalInfo(bookingDto.getAdditionalInfo())
                .bookingStart(bookingDto.getBookingStart())
                .bookingEnd(bookingDto.getBookingEnd())
                .roomId(resultDto.getRoomId())
                .bookingPrice(resultDto.getPrice())
                .build();
        bookingRepository.save(bookingEntity);
    }

    private boolean isFreeForBooking(Room room, LocalDate start, LocalDate end) {
        return bookingRepository.findBookingInInterval(room.getId(), start, end)
                .isEmpty();
    }

    private Integer calculatePrice(BookingDto bookingDto) {
        Integer daysQuantity = Period.between(bookingDto.getBookingStart(), bookingDto.getBookingEnd()).getDays();
        if (bookingDto.getIsSpayed().equals(false)) {
            return Math.toIntExact(Math.round(daysQuantity * DEFAULT_PRICE * 1.15));
        }
        return daysQuantity * DEFAULT_PRICE;
    }
}
