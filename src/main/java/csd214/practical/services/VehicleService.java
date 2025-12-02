package csd214.practical.services;

import csd214.practical.entities.*;
import csd214.practical.repositories.Repository;

import java.util.List;
import java.util.Optional;

public class VehicleService {

    private final Repository<VehicleEntity> repo;

    public VehicleService(Repository<VehicleEntity> repo) {
        this.repo = repo;
    }

    public CarEntity createCar(String make, String model, int year, int numDoors) {
        CarEntity c = new CarEntity();
        c.setMake(make);
        c.setModel(model);
        c.setYear(year);
        c.setNumDoors(numDoors);
        return (CarEntity) repo.save(c);
    }

    public MotorcycleEntity createMotorcycle(String make, String model, int year, boolean hasSidecar) {
        MotorcycleEntity m = new MotorcycleEntity();
        m.setMake(make);
        m.setModel(model);
        m.setYear(year);
        m.setHasSidecar(hasSidecar);
        return (MotorcycleEntity) repo.save(m);
    }

    public List<VehicleEntity> getAllVehicles() {
        return repo.findAll();
    }

    public Optional<VehicleEntity> findById(Long id) {
        return repo.findById(id);
    }

    public VehicleEntity save(VehicleEntity v) {
        return repo.save(v);
    }

    public boolean deleteById(Long id) {
        Optional<VehicleEntity> v = repo.findById(id);
        if (v.isPresent()) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
