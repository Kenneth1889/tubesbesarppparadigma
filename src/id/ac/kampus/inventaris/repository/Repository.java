package id.ac.kampus.inventaris.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T> {
    List<T> findAll();
    Optional<T> findById(String id);
    void save(T entity);
    void deleteById(String id);
}
