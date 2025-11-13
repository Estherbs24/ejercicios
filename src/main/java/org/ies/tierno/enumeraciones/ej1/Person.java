package org.ies.tierno.enumeraciones.ej1;

import java.util.Objects;

public class Person {
    private String name;
    private String surname;
    private String civil;
    private String dni;
    private int age;

    public Person(String name, String surname, String civil, String dni, int age) {
        this.name = name;
        this.surname = surname;
        this.civil = civil;
        this.dni = dni;
        this.age = age;
    }

    public void printPerson() {
        System.out.println("Hola soy " + name + " " + surname + " y mi DNI/NIF es " + dni);
    }
}