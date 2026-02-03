package ru.itis.oris.repository.impl;

import ru.itis.oris.config.JdbcTemplate;
import ru.itis.oris.entity.Room;
import ru.itis.oris.mapper.impl.RoomRowMapper;
import ru.itis.oris.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public class RoomRepository implements CrudRepository<Room, Long> {
    private static final String FIND_ALL_SQL = "select * from room";
    private static final String FIND_BY_ID_SQL = "select * from room where id = ?";
    private static final String SAVE_SQL = "insert into room(name, terms) values (?, ?)";
    private static final String UPDATE_SQL = "update room set name = ?, terms = ? where id = ?";
    private static final String DELETE_BY_ID_SQL = "delete from room where id = ?";

    private final RoomRowMapper roomRowMapper = new RoomRowMapper();
    private final JdbcTemplate jdbcTemplate;

    public RoomRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Room> findAll() {
        return jdbcTemplate.execute(FIND_ALL_SQL, roomRowMapper);
    }

    @Override
    public Optional<Room> findById(Long id) {
        List<Room> rooms = jdbcTemplate.execute(FIND_BY_ID_SQL, roomRowMapper, id);
        if (rooms.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + rooms.size());
        }
        return rooms.stream().findAny();
    }

    @Override
    public void save(Room room) {
        jdbcTemplate.update(SAVE_SQL, room.getName(), room.getTerms());
    }

    @Override
    public void update(Room room) {
        jdbcTemplate.update(UPDATE_SQL, room.getName(), room.getTerms(), room.getId());
    }

    @Override
    public void deleteById(Long roomId) {
        jdbcTemplate.update(DELETE_BY_ID_SQL, roomId);
    }
}
