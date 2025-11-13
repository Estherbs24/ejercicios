package org.ies.tierno.pojosexercises.ej4.reader;

import java.util.Scanner;
import org.ies.tierno.pojosexercises.ej4.model.Client;

public class ClientReader {
    private final Scanner scanner;
    public ClientReader(Scanner scanner){
        this.scanner = scanner;
    }
    public Client read(){
        System.out.println("Introduce la información del cliente");
        System.out.println("NIF:");
        String nif = scanner.nextLine();

        System.out.println("Nombre:");
        String name = scanner.nextLine();

        System.out.println("Apellidos:");
        String surname = scanner.nextLine();

        return new Client(nif, name, surname);
    }
}
