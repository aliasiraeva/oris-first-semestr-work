package ru.itis.oris.repository.impl;

import ru.itis.oris.config.JdbcTemplate;
import ru.itis.oris.entity.User;
import ru.itis.oris.mapper.RowMapper;
import ru.itis.oris.mapper.impl.UserRowMapper;
import ru.itis.oris.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public class UserRepository implements CrudRepository<User, Long> {
    private static final String FIND_ALL_SQL = "select * from \"user\"";
    private static final String FIND_BY_ID_SQL = "select * from \"user\" where id = ?";
    private static final String FIND_BY_PHONE_NUMBER_SQL = "select * from \"user\" where phone_number = ?";
    private static final String SAVE_USER_SQL = "insert into \"user\" (phone_number, password) values (?, ?)";
    private static final String UPDATE_USER_SQL = "update \"user\" set phone_number = ?, password = ? where id = ?";
    private static final String DELETE_BY_ID_SQL = "delete from \"user\" where id = ?";

    private final RowMapper<User> rowMapper = new UserRowMapper();
    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<User> findAll() {
        return jdbcTemplate.execute(FIND_ALL_SQL, rowMapper);
    }

    @Override
    public Optional<User> findById(Long id) {
        List<User> users = jdbcTemplate.execute(FIND_BY_ID_SQL, rowMapper, id);
        if (users.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + users.size() + " for id: " + id);
        }
        return users.stream().findAny();
    }

    public Optional<User> findByPhoneNumber(String phoneNumber) {
        List<User> users = jdbcTemplate.execute(FIND_BY_PHONE_NUMBER_SQL, rowMapper, phoneNumber);
        if (users.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + users.size() + " for phoneNumber: " + phoneNumber);
        }
        return users.stream().findAny();
    }

    @Override
    public void save(User user) {
        jdbcTemplate.update(SAVE_USER_SQL, user.getPhoneNumber(), user.getPassword());
    }

    @Override
    public void update(User user) {
        jdbcTemplate.update(UPDATE_USER_SQL, user.getPhoneNumber(), user.getPassword(), user.getId());
    }

    @Override
    public void deleteById(Long id) {
        jdbcTemplate.update(DELETE_BY_ID_SQL, id);
    }
}
