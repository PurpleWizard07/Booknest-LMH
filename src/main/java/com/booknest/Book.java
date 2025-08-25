package com.booknest;

// Book class represents a library book demonstrating encapsulation
public class Book {
    // Private fields hide data from outside code (encapsulation)
    private String isbn;
    private String title;
    private String author;

    // Constructor to initialize a Book object
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;         // Set ISBN
        this.title = title;       // Set title
        this.author = author;     // Set author
    }

    // Getter for ISBN
    public String getIsbn() {
        return isbn;
    }

    // Setter for ISBN
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Setter for title
    public void setTitle(String title) {
        this.title = title;
    }

    // Getter for author
    public String getAuthor() {
        return author;
    }

    // Setter for author
    public void setAuthor(String author) {
        this.author = author;
    }

    // Method to return a formatted string with book details
    public String getDetails() {
        return "ISBN: " + isbn + ", Title: " + title + ", Author: " + author;
    }
}
