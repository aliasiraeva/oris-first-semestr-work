package ru.itis.oris.mapper.impl;

import ru.itis.oris.entity.User;
import ru.itis.oris.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserRowMapper implements RowMapper<User> {
    @Override
    public List<User> mapRow(ResultSet resultSet) throws SQLException {
        List<User> users = new ArrayList<>();
        while (resultSet.next()) {
            users.add(User.builder()
                    .id(resultSet.getLong("id"))
                    .phoneNumber(resultSet.getString("phone_number"))
                    .password(resultSet.getString("password"))
                    .build());
        }
        return users;
    }
}
