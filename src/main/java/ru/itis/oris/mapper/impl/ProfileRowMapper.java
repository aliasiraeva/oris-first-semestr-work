package ru.itis.oris.mapper.impl;

import ru.itis.oris.entity.Profile;
import ru.itis.oris.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfileRowMapper implements RowMapper<Profile> {
    @Override
    public List<Profile> mapRow(ResultSet resultSet) throws SQLException {
        List<Profile> profiles = new ArrayList<>();
        while (resultSet.next()) {
            profiles.add(Profile.builder()
                    .id(resultSet.getLong("id"))
                    .userId(resultSet.getLong("user_id"))
                    .firstName(resultSet.getString("first_name"))
                    .lastName(resultSet.getString("last_name"))
                    .birthDate(resultSet.getDate("birth_date").toLocalDate())
                    .email(resultSet.getString("email"))
                    .build());
        }
        return profiles;
    }
}
