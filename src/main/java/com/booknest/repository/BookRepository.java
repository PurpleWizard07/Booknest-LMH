package com.booknest.repository;

import com.booknest.Book;
import java.util.List;
import java.util.Optional;

public interface BookRepository {
    void addBook(Book book);
    boolean updateBook(String isbn, String title, String author);
    boolean deleteBook(String isbn);
    Optional<Book> findByIsbn(String isbn);
    List<Book> findAll();
    List<Book> findByTitle(String title);
    List<Book> findByAuthor(String author);
}
