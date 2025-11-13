package org.ies.tierno.pojosexercises.ej3.reader;

import java.util.Scanner;

import org.ies.tierno.pojosexercises.ej3.model.Author;
import org.ies.tierno.pojosexercises.ej3.model.Book;

public class BooksReader {
    private final Scanner scanner;
    private final AuthorReader authorReader;
    public BooksReader(Scanner scanner, AuthorReader authorReader){
        this.scanner = scanner;
        this.authorReader = authorReader;
    }
    public Book read(){
        System.out.println("Introduce la información del libro:");
        System.out.println("ISBN:");
        String isbn = scanner.nextLine();

        System.out.println("Título:");
        String title = scanner.nextLine();

        System.out.println("Año:");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.println("¿Cuantos autores tiene?:");
        int cant = scanner.nextInt();
        scanner.nextLine();
        Author[] authors = new Author[cant];
        for(int i = 0; i < authors.length; i++){
            authors[i] = authorReader.read();
        }

        return new Book(isbn, title, year, authors);
    }
}
