package csd214.practical;

import csd214.practical.entities.VehicleEntity;
import csd214.practical.repositories.Repository;
import csd214.practical.repositories.InMemoryVehicleRepository;
import csd214.practical.repositories.MySQLVehicleRepository;
import csd214.practical.services.VehicleService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Choose repository: 1 = In-Memory, 2 = MySQL");
        String choice = sc.nextLine();

        Repository<VehicleEntity> repo;

        if (choice.equals("1")) {
            repo = new InMemoryVehicleRepository();
        } else {
            repo = new MySQLVehicleRepository();
        }

        try {
            VehicleService service = new VehicleService(repo);
            App app = new App(service);
            app.run();
        } finally {
            repo.close();
        }
    }
}
