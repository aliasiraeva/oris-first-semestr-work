package ru.itis.oris.mapper.impl;

import ru.itis.oris.entity.Booking;
import ru.itis.oris.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingRowMapper implements RowMapper<Booking> {
    @Override
    public List<Booking> mapRow(ResultSet resultSet) throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        while (resultSet.next()) {
            bookings.add(Booking.builder()
                    .id(resultSet.getLong("id"))
                    .userId(resultSet.getLong("user_id"))
                    .petName(resultSet.getString("pet_name"))
                    .petCategory(resultSet.getString("pet_category"))
                    .isSpayed(resultSet.getBoolean("is_spayed"))
                    .petPassport(resultSet.getString("pet_passport"))
                    .additionalInfo(resultSet.getString("additional_info"))
                    .bookingStart(resultSet.getObject("booking_start", LocalDate.class))
                    .bookingEnd(resultSet.getObject("booking_end", LocalDate.class))
                    .roomId(resultSet.getLong("room_id"))
                    .bookingPrice(resultSet.getInt("price"))
                    .build());
        }
        return bookings;
    }
}
