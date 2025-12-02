package csd214.practical.repositories;

import csd214.practical.entities.VehicleEntity;
import jakarta.persistence.*;
import java.util.List;
import java.util.Optional;

public class MySQLVehicleRepository implements Repository<VehicleEntity> {

    private final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("csd214_practical");


    @Override
    public Optional<VehicleEntity> findById(Long id) {
        EntityManager em = emf.createEntityManager();
        VehicleEntity v = em.find(VehicleEntity.class, id);
        em.close();
        return Optional.ofNullable(v);
    }

    @Override
    public List<VehicleEntity> findAll() {
        EntityManager em = emf.createEntityManager();
        List<VehicleEntity> list = em
                .createQuery("SELECT v FROM VehicleEntity v", VehicleEntity.class)
                .getResultList();
        em.close();
        return list;
    }

    @Override
    public VehicleEntity save(VehicleEntity vehicle) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        if (vehicle.getId() == null) {
            em.persist(vehicle);
        } else {
            vehicle = em.merge(vehicle);
        }

        tx.commit();
        em.close();
        return vehicle;
    }

    @Override
    public void deleteById(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        VehicleEntity v = em.find(VehicleEntity.class, id);
        if (v != null) em.remove(v);

        tx.commit();
        em.close();
    }

    @Override
    public void close() {
        emf.close();
    }
}
