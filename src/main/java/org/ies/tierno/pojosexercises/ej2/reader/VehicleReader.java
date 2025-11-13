package org.ies.tierno.pojosexercises.ej2.reader;

import java.util.Scanner;

import org.ies.tierno.pojosexercises.ej2.model.Vehicle;

import org.ies.tierno.pojosexercises.ej2.model.VehicleType;

public class VehicleReader {
    public final Scanner scanner;
    public VehicleReader(Scanner scanner){
        this.scanner = scanner;
    }
    public Vehicle read(){
        System.out.println("Introduce los datos del vehículo");

        VehicleType vehicleType = null;
        do{
            System.out.println("Tipo de vehiculo:");
            System.out.println("1. Coche");
            System.out.println("2. Camión");
            System.out.println("3. Moto");
            int index = scanner.nextInt();
            scanner.nextLine();
            if(index == 1){
                vehicleType = vehicleType.Car;
            }else if(index == 2){
                vehicleType = vehicleType.Truck;
            }else if(index == 3) {
                vehicleType = vehicleType.Motorbike;
            }else{
                System.out.println("Esa opción no es válida");
            }
        }while(vehicleType == null);

        System.out.print("Velocidad máxima:");
        String maxSpeed = scanner.nextLine();

        System.out.println("Color:");
        String color = scanner.nextLine();

        System.out.println("Matricula:");
        String plate = scanner.nextLine();

        Vehicle vehicle = new Vehicle(vehicleType, maxSpeed, color,plate);
        return vehicle;
    }
}
