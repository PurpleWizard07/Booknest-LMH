package com.booknest.repository;

import com.booknest.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class InMemoryBookRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>();

    @Override
    public void addBook(Book book) {
        books.add(book);
    }

    @Override
    public boolean updateBook(String isbn, String title, String author) {
        Optional<Book> bookOpt = findByIsbn(isbn);
        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            book.setTitle(title);
            book.setAuthor(author);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteBook(String isbn) {
        return books.removeIf(book -> book.getIsbn().equals(isbn));
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return books.stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst();
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public List<Book> findByTitle(String title) {
        return books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> findByAuthor(String author) {
        return books.stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }
}
