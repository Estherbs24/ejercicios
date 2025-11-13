package org.ies.tierno.pojosexercises.ej2.reader;

import java.util.Scanner;

import org.ies.tierno.pojosexercises.ej2.model.Garage;

public class GarageReader {
    private final Scanner scanner;
    private final VehicleReader vehicleReader;
    public GarageReader(Scanner scanner, VehicleReader vehicleReader){
        this.scanner = scanner;
        this.vehicleReader = vehicleReader;
    }
    public Garage read(){
        System.out.println("Introduce los datos del garaje");
        System.out.println("Nombre:");
        String name = scanner.nextLine();
        System.out.println("Dirección:");
        String address = scanner.nextLine();
        int numVehicles;
        do {
            System.out.println("Cuantos vehículos tiene:");
            numVehicles = scanner.nextInt();
            scanner.nextLine();
        }while

    }
}
