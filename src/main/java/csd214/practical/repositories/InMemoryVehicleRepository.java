package csd214.practical.repositories;

import csd214.practical.entities.VehicleEntity;
import java.util.*;

public class InMemoryVehicleRepository implements Repository<VehicleEntity> {

    private Map<Long, VehicleEntity> storage = new HashMap<>();
    private long nextId = 1;

    @Override
    public Optional<VehicleEntity> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<VehicleEntity> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public VehicleEntity save(VehicleEntity entity) {
        try {
            var field = VehicleEntity.class.getDeclaredField("id");
            field.setAccessible(true);
            Long id = (Long) field.get(entity);

            if (id == null) {
                field.set(entity, nextId++);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }
}
