package org.ies.tierno.pojosexercises.ej3.reader;

import java.util.Scanner;
import org.ies.tierno.pojosexercises.ej3.model.Author;

public class AuthorReader {
    private final Scanner scanner;
    public AuthorReader(Scanner scanner){
        this.scanner = scanner;
    }
    public Author read(){
        System.out.println("Introduce los datos del autor");
        System.out.println("NIF:");
        String nif = scanner.nextLine();

        System.out.println("Nombre:");
        String name = scanner.nextLine();

        System.out.println("Apellido:");
        String surname = scanner.nextLine();


        return new Author(nif, name, surname);
    }
}
