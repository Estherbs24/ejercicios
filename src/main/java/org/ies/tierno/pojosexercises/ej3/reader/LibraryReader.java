package org.ies.tierno.pojosexercises.ej3.reader;

import java.util.Scanner;
import org.ies.tierno.pojosexercises.ej3.model.Library;
import org.ies.tierno.pojosexercises.ej3.model.Book;

public class LibraryReader {
    private final Scanner scanner;
    private final BooksReader bookReader;
    public LibraryReader(Scanner scanner, BooksReader bookReader){
        this.scanner = scanner;
        this.bookReader = bookReader;
    }
    public Library read(){
        System.out.println("Introduce la información de la biblioteca:");
        System.out.println("Nombre:");
        String name = scanner.nextLine();

        System.out.println("Cuantos libros tiene:");
        int cant = scanner.nextInt();
        scanner.nextLine();
        Book[] book = new Book[cant];
        for(int i = 0; i < book.length; i++){
            book[i] = bookReader.read();
        }

        return new Library(name, book);
    }
}
