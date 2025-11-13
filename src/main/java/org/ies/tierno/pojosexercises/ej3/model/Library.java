package org.ies.tierno.pojosexercises.ej3.model;

import java.util.Arrays;
import java.util.Objects;

public class Library {
    private String name;
    private Book[] books;

    public Library(String name, Book[] book){
        this.books = books;
        this.name = name;
    }

    public boolean hasBook(String isbn){
        for(Book book : books){
            if(book.getIsbn().equals(isbn)){
                return true;
            }
        }
        return false;
    }
    public boolean hasAuthor(String nif){
        for(Book book : books){
            if(book.hasAuthor(nif)){
                return true;
            }
        }
        return false;
    }

    public int countBooks(String nif){
        int cant = 0;
        for(Book book : books){
            if(book.hasAuthor(nif)){
                cant++;
            }
        }
        return cant;
    }

    public int countYearBooks(int year){
        int cant = 0;
        for(Book book : books){
            if(book.getYear() == year){
                cant++;
            }
        }
        return cant;
    }

    public Book findBook(String isbn){
        for(Book book : books){
            if(book.getIsbn().equals(isbn)){
                return book;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Book[] getBooks() {
        return books;
    }

    public void setBook(Book[] books) {
        this.books = books;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Library that = (Library) o;
        return Objects.equals(name, that.name) && Objects.deepEquals(books, that.books);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, Arrays.hashCode(books));
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "name='" + name + '\'' +
                ", book=" + Arrays.toString(books) +
                '}';
    }
}
