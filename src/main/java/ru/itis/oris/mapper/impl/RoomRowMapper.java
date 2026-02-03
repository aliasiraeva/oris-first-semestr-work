package ru.itis.oris.mapper.impl;

import ru.itis.oris.entity.Room;
import ru.itis.oris.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomRowMapper implements RowMapper<Room> {

    @Override
    public List<Room> mapRow(ResultSet resultSet) throws SQLException {
        List<Room> rooms = new ArrayList<>();
        while (resultSet.next()) {
            rooms.add(Room.builder()
                    .id(resultSet.getLong("id"))
                    .name(resultSet.getString("name"))
                    .terms(resultSet.getString("terms"))
                    .build());
        }
        return rooms;
    }
}
