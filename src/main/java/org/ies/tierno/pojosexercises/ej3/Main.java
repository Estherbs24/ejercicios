package org.ies.tierno.pojosexercises.ej3;

import org.ies.tierno.pojosexercises.ej3.model.Library;
import org.ies.tierno.pojosexercises.ej3.reader.AuthorReader;
import org.ies.tierno.pojosexercises.ej3.reader.BooksReader;
import org.ies.tierno.pojosexercises.ej3.reader.LibraryReader;

import java.util.Scanner;


public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        AuthorReader authorReader = new AuthorReader(scanner);
        BooksReader bookReader = new BooksReader(scanner, authorReader);
        LibraryReader libraryReader = new LibraryReader(scanner, bookReader);

        Library library = libraryReader.read();
        
    }
}
