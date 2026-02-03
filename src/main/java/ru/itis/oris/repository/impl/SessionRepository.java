package ru.itis.oris.repository.impl;

import ru.itis.oris.config.JdbcTemplate;
import ru.itis.oris.entity.Session;
import ru.itis.oris.mapper.RowMapper;
import ru.itis.oris.mapper.impl.SessionRowMapper;
import ru.itis.oris.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public class SessionRepository implements CrudRepository<Session, Long> {
    private static final String FIND_ALL_SQL = "select * from session";
    private static final String FIND_BY_TOKEN_SQL = "select * from session where token = ?";
    private static final String FIND_BY_ID_SQL = "select * from session where id = ?";
    private static final String SAVE_SESSION_SQL = "insert into session (user_id, token) values (?, ?)";
    private static final String UPDATE_SESSION_SQL = "update session set user_id = ?, token = ? where id = ?";
    private static final String DELETE_BY_ID_SQL = "delete from session where id = ?";
    private static final String DELETE_BY_TOKEN_SQL = "delete from session where token = ?";

    private final RowMapper<Session> rowMapper = new SessionRowMapper();
    private final JdbcTemplate jdbcTemplate;

    public SessionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Session> findAll() {
        return jdbcTemplate.execute(FIND_ALL_SQL, rowMapper);
    }

    public Optional<Session> findByToken(String token) {
        List<Session> sessions =  jdbcTemplate.execute(FIND_BY_TOKEN_SQL, rowMapper, token);
        if (sessions.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + sessions.size() + " for token: " + token);
        }
        return sessions.stream().findAny();
    }

    @Override
    public Optional<Session> findById(Long id) {
        List<Session> sessions =  jdbcTemplate.execute(FIND_BY_ID_SQL, rowMapper, id);
        if (sessions.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + sessions.size() + " for id: " + id);
        }
        return sessions.stream().findAny();
    }

    @Override
    public void save(Session session) {
        jdbcTemplate.update(SAVE_SESSION_SQL, session.getUserId(), session.getToken());
    }

    @Override
    public void update(Session session) {
        jdbcTemplate.update(UPDATE_SESSION_SQL, session.getUserId(), session.getToken(), session.getId());
    }

    @Override
    public void deleteById(Long id) {
        jdbcTemplate.update(DELETE_BY_ID_SQL, id);
    }

    public void deleteByToken(String token) {
        jdbcTemplate.update(DELETE_BY_TOKEN_SQL, token);
    }
}
