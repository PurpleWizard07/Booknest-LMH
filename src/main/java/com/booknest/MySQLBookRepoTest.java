package com.booknest;

import com.booknest.repository.BookRepository;
import com.booknest.repository.MySQLBookRepository;

import java.util.List;
import java.util.Optional;

public class MySQLBookRepoTest {
    public static void main(String[] args) {
        BookRepository repo = new MySQLBookRepository();

        // 1. Add a book
        Book book = new Book("1234567890", "Clean Code", "Robert C. Martin");
        repo.addBook(book);
        System.out.println("Added book: " + book.getTitle());

        // 2. Fetch and print all books
        List<Book> allBooks = repo.findAll();
        System.out.println("All books in DB:");
        allBooks.forEach(b -> System.out.println(b.getIsbn() + ": " + b.getTitle() + " by " + b.getAuthor()));

        // 3. Find by ISBN
        Optional<Book> found = repo.findByIsbn("1234567890");
        if (found.isPresent()) {
            System.out.println("Found book by ISBN: " + found.get().getTitle());
        } else {
            System.out.println("Book not found");
        }

        // 4. Update book
        boolean updated = repo.updateBook("1234567890", "Clean Code (Updated)", "Robert Martin");
        System.out.println("Update success: " + updated);

        // 5. Delete book
        boolean deleted = repo.deleteBook("1234567890");
        System.out.println("Delete success: " + deleted);
    }
}
