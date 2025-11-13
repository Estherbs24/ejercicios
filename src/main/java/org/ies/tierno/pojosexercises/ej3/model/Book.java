package org.ies.tierno.pojosexercises.ej3.model;

import java.util.Arrays;
import java.util.Objects;

public class Book {
    private String isbn;
    private String title;
    private int year;
    private Author[] authors;

    public Book(String isbn, String title, int year, Author[] authors) {
        this.isbn = isbn;
        this.title = title;
        this.year = year;
        this.authors = authors;
    }

    public boolean hasAuthor(String nif){
        for(Author author : authors){
            if(author.getNif().equals(nif)){
                return true;
            }
        }
        return false;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Author[] getAuthors() {
        return authors;
    }

    public void setAuthors(Author[] authors) {
        this.authors = authors;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book libros = (Book) o;
        return year == libros.year && Objects.equals(isbn, libros.isbn) && Objects.equals(title, libros.title) && Objects.deepEquals(authors, libros.authors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn, title, year, Arrays.hashCode(authors));
    }

    @Override
    public String toString() {
        return "Libros{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", authors=" + Arrays.toString(authors) +
                '}';
    }
}
