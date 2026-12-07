package repository;

import domain.Entity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface Repository<ID, E extends Entity<ID>> {
    E save(E entity);
    Optional<E> findById(ID id);
    List <E> findAll();
    boolean update(E entity);
    boolean delete(ID id);

}
