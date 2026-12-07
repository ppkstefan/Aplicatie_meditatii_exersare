package repository;

import domain.Entity;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

public class InMemoryRepository<E extends Entity<Integer>> implements Repository<Integer, E> {
    private final Map<Integer, E> entities = new HashMap<>();
    private int nextId=1;

    @Override
    public E save(E entity){
        if(entity==null){
            throw new IllegalArgumentException("Entity cannot be null");
        }
        if(entity.getId()==null){
            entity.setId(nextId++);
        }
        entities.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<E> findById(Integer id){
        if(id==null) {
            throw new IllegalArgumentException("ID cannot be null.");
        }
        return Optional.ofNullable(entities.get(id));
    }

    @Override
    public List<E> findAll(){
        return new ArrayList<>(entities.values());
    }

    @Override
    public boolean update(E entity){
        if(entity==null)
            throw new IllegalArgumentException("object cannot be null");
        if(!entities.containsKey(entity.getId())){
            return false;
        }
        entities.put(entity.getId(), entity);
        return true;
    }

    @Override
    public boolean delete(Integer id){
        if(id==null)
            throw new IllegalArgumentException("Id cannot be null");
        return entities.remove(id) != null;
    }


}
