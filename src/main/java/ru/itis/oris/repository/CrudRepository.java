package ru.itis.oris.repository;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T, ID> {
    List<T> findAll();
    Optional<T> findById(ID id);
    void save(T object);
    void update(T object);
    void deleteById(ID id);
}
