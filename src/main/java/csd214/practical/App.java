package csd214.practical;


import csd214.practical.entities.*;
import csd214.practical.services.VehicleService;
// + java.util imports, etc

import java.util.List;
import java.util.Scanner;

public class App {

    private final Scanner in = new Scanner(System.in);
    private final VehicleService service;

    public App(VehicleService service) {
        this.service = service;
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = in.nextLine();

            switch (choice) {
                case "1" -> listVehicles();
                case "2" -> addVehicle();
                case "3" -> updateVehicle();
                case "4" -> deleteVehicle();
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- VEHICLE INVENTORY MENU ---");
        System.out.println("1. List All Vehicles");
        System.out.println("2. Add Vehicle");
        System.out.println("3. Update Vehicle");
        System.out.println("4. Delete Vehicle");
        System.out.println("0. Quit");
        System.out.print("Enter choice: ");
    }

    private void addVehicle() {
        System.out.print("Car or Motorcycle? (c/m): ");
        String type = in.nextLine();

        System.out.print("Make: ");
        String make = in.nextLine();

        System.out.print("Model: ");
        String model = in.nextLine();

        System.out.print("Year: ");
        int year = Integer.parseInt(in.nextLine());

        if (type.equalsIgnoreCase("c")) {
            System.out.print("Number of doors: ");
            int doors = Integer.parseInt(in.nextLine());
            service.createCar(make, model, year, doors);
        } else {
            System.out.print("Has sidecar? (true/false): ");
            boolean sidecar = Boolean.parseBoolean(in.nextLine());
            service.createMotorcycle(make, model, year, sidecar);
        }

        System.out.println("Vehicle added!");
    }

    private void listVehicles() {
        List<VehicleEntity> list = service.getAllVehicles();
        if (list.isEmpty()) {
            System.out.println("No vehicles.");
            return;
        }

        for (VehicleEntity v : list) {
            System.out.print("ID: " + v.getId());
            System.out.print(" | " + v.getMake() + " " + v.getModel());
            System.out.print(" | Year: " + v.getYear());

            if (v instanceof CarEntity c)
                System.out.println(" | Car | Doors: " + c.getNumDoors());
            else if (v instanceof MotorcycleEntity m)
                System.out.println(" | Motorcycle | Sidecar: " + m.isHasSidecar());
        }
    }

    private void updateVehicle() {
        System.out.print("Enter ID to update: ");
        long id = Long.parseLong(in.nextLine());

        var opt = service.findById(id);
        if (opt.isEmpty()) {
            System.out.println("Not found.");
            return;
        }
        VehicleEntity v = opt.get();

        System.out.print("New make: ");
        v.setMake(in.nextLine());
        System.out.print("New model: ");
        v.setModel(in.nextLine());
        System.out.print("New year: ");
        v.setYear(Integer.parseInt(in.nextLine()));

        if (v instanceof CarEntity c) {
            System.out.print("New doors: ");
            c.setNumDoors(Integer.parseInt(in.nextLine()));
        } else if (v instanceof MotorcycleEntity m) {
            System.out.print("Has sidecar? (true/false): ");
            m.setHasSidecar(Boolean.parseBoolean(in.nextLine()));
        }

        service.save(v);
        System.out.println("Updated.");
    }

    private void deleteVehicle() {
        System.out.print("Enter ID to delete: ");
        long id = Long.parseLong(in.nextLine());

        if (service.deleteById(id))
            System.out.println("Deleted.");
        else
            System.out.println("Not found.");
    }
}
