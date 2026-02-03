package ru.itis.oris.repository.impl;

import ru.itis.oris.config.JdbcTemplate;
import ru.itis.oris.entity.Profile;
import ru.itis.oris.mapper.impl.ProfileRowMapper;
import ru.itis.oris.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public class ProfileRepository implements CrudRepository<Profile, Long> {
    private static final String FIND_ALL_SQL = "select * from profile";
    private static final String FIND_BY_ID_SQL = "select * from profile where id = ?";
    private static final String FIND_BY_USER_ID_SQL = "select * from profile where user_id = ?";
    private static final String SAVE_SQL = """
            insert into profile(user_id, first_name, last_name, birth_date, email)
            values (?, ?, ?, ?, ?)
            """;
    private static final String UPDATE_SQL = """
            update profile
            set user_id = ?, first_name = ?, last_name = ?, birth_date = ?, email = ?
            where id = ?
            """;
    private static final String DELETE_BY_ID_SQL = "delete from profile where id = ?";

    private final ProfileRowMapper profileRowMapper = new ProfileRowMapper();
    private final JdbcTemplate jdbcTemplate;

    public ProfileRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Profile> findAll() {
        return jdbcTemplate.execute(FIND_ALL_SQL, profileRowMapper);
    }

    @Override
    public Optional<Profile> findById(Long id) {
        List<Profile> profiles = jdbcTemplate.execute(FIND_BY_ID_SQL, profileRowMapper, id);
        if (profiles.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + profiles.size());
        }
        return profiles.stream().findAny();
    }

    public Optional<Profile> findByUserId(Long userId) {
        List<Profile> profiles = jdbcTemplate.execute(FIND_BY_USER_ID_SQL, profileRowMapper, userId);
        if (profiles.size() > 1) {
            throw new RuntimeException("Incorrect results size: " + profiles.size());
        }
        return profiles.stream().findAny();
    }

    @Override
    public void save(Profile profile) {
        jdbcTemplate.update(SAVE_SQL, profile.getUserId(), profile.getFirstName(),
                profile.getLastName(), profile.getBirthDate(), profile.getEmail());
    }

    @Override
    public void update(Profile profile) {
        jdbcTemplate.update(UPDATE_SQL, profile.getUserId(), profile.getFirstName(),
                profile.getLastName(), profile.getBirthDate(), profile.getEmail(), profile.getId());
    }

    @Override
    public void deleteById(Long profileId) {
        jdbcTemplate.update(DELETE_BY_ID_SQL, profileId);
    }
}
