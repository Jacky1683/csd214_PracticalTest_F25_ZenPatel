package csd214.practical.entities;

import jakarta.persistence.Entity;

@Entity
public class CarEntity extends VehicleEntity {

    private int numDoors;

    public int getNumDoors() { return numDoors; }
    public void setNumDoors(int numDoors) { this.numDoors = numDoors; }
}
