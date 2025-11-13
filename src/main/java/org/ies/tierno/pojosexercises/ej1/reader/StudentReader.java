package org.ies.tierno.pojosexercises.ej1.reader;

import java.util.Scanner;

import org.ies.tierno.pojosexercises.ej1.model.Student;

public class StudentReader {
    private final Scanner scanner;
    public StudentReader(Scanner scanner){
        this.scanner = scanner;
    }
    public Student read(){
        System.out.println("Introduce los datos del estudiante");
        System.out.println("Nombre del estudiante:");
        String name = scanner.nextLine();

        System.out.println("Apellidos del estudiante:");
        String surname = scanner.nextLine();

        System.out.println("Dirección del estudiante:");
        String address = scanner.nextLine();

        Student student = new Student(name, surname, address);
        return student;
    }
}
