package ru.itis.oris.repository.impl;

import ru.itis.oris.config.JdbcTemplate;
import ru.itis.oris.entity.Booking;
import ru.itis.oris.mapper.impl.BookingRowMapper;
import ru.itis.oris.repository.CrudRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class BookingRepository implements CrudRepository<Booking, Long> {
    private static final String FIND_ALL_SQL = "select * from booking";
    private static final String FIND_BY_ID_SQL = "select * from booking where id = ?";
    private static final String SAVE_SQL = """
            insert into booking (user_id, pet_name, pet_category, is_spayed, pet_passport,
                                 additional_info, booking_start, booking_end, room_id, price)
            values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
    private static final String UPDATE_SQL = """
            update booking set user_id = ?, pet_name = ?, pet_category = ?, is_spayed = ?, pet_passport = ?,
            additional_info = ?, booking_start = ?, booking_end = ?, room_id = ?, price = ?
            where id = ?
            """;
    private static final String DELETE_BY_ID_SQL = "delete from booking where id = ?";
    private static final String FIND_IN_INTERVAL_SQL = """
            select * from booking b
            where b.room_id = ?
            and ((b.booking_start >= ? and b.booking_start < ?)
            or (b.booking_end > ? and b.booking_end <= ?))
            """;

    private final BookingRowMapper bookingRowMapper = new BookingRowMapper();
    private final JdbcTemplate jdbcTemplate;

    public BookingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Booking> findAll() {
        return jdbcTemplate.execute(FIND_ALL_SQL, bookingRowMapper);
    }

    @Override
    public Optional<Booking> findById(Long id) {
        List<Booking> bookings = jdbcTemplate.execute(FIND_BY_ID_SQL, bookingRowMapper, id);
        if (bookings.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + bookings.size());
        }
        return bookings.stream().findAny();
    }

    @Override
    public void save(Booking booking) {
        jdbcTemplate.update(SAVE_SQL, booking.getUserId(), booking.getPetName(), booking.getPetCategory(),
                booking.getIsSpayed(), booking.getPetPassport(), booking.getAdditionalInfo(), booking.getBookingStart(),
                booking.getBookingEnd(), booking.getRoomId(), booking.getBookingPrice());
    }

    @Override
    public void update(Booking booking) {
        jdbcTemplate.update(UPDATE_SQL, booking.getUserId(), booking.getPetName(), booking.getPetCategory(),
                booking.getIsSpayed(), booking.getPetPassport(), booking.getAdditionalInfo(), booking.getBookingStart(),
                booking.getBookingEnd(), booking.getRoomId(), booking.getBookingPrice(), booking.getId());
    }

    @Override
    public void deleteById(Long bookingId) {
        jdbcTemplate.update(DELETE_BY_ID_SQL, bookingId);
    }

    public Optional<Booking> findBookingInInterval(Long roomId, LocalDate start, LocalDate end) {
        List<Booking> bookings = jdbcTemplate.execute(FIND_IN_INTERVAL_SQL, bookingRowMapper, roomId, start, end, start, end);
        if (bookings.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + bookings.size());
        }
        return bookings.stream().findAny();
    }
}
