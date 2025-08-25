package com.booknest.repository;

import com.booknest.Book;
import com.booknest.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MySQLBookRepository implements BookRepository {

    public MySQLBookRepository() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load driver
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found.", e);
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            DatabaseConfig.getUrl(), 
            DatabaseConfig.getUsername(), 
            DatabaseConfig.getPassword()
        );
    }

    @Override
    public void addBook(Book book) {
        String sql = "INSERT INTO books (isbn, title, author) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting book", e);
        }
    }

    @Override
    public boolean updateBook(String isbn, String title, String author) {
        String sql = "UPDATE books SET title = ?, author = ? WHERE isbn = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, isbn);
            int updated = ps.executeUpdate();
            return updated > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error updating book", e);
        }
    }

    @Override
    public boolean deleteBook(String isbn) {
        String sql = "DELETE FROM books WHERE isbn = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);
            int deleted = ps.executeUpdate();
            return deleted > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting book", e);
        }
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        String sql = "SELECT isbn, title, author FROM books WHERE isbn = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Book book = new Book(rs.getString("isbn"), rs.getString("title"), rs.getString("author"));
                return Optional.of(book);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding book by ISBN", e);
        }
    }

    @Override
    public List<Book> findAll() {
        String sql = "SELECT isbn, title, author FROM books";
        List<Book> books = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                books.add(new Book(rs.getString("isbn"), rs.getString("title"), rs.getString("author")));
            }
            return books;
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving all books", e);
        }
    }

    @Override
    public List<Book> findByTitle(String title) {
        String sql = "SELECT isbn, title, author FROM books WHERE LOWER(title) LIKE ?";
        List<Book> books = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + title.toLowerCase() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                books.add(new Book(rs.getString("isbn"), rs.getString("title"), rs.getString("author")));
            }
            return books;
        } catch (SQLException e) {
            throw new RuntimeException("Error searching books by title", e);
        }
    }

    @Override
    public List<Book> findByAuthor(String author) {
        String sql = "SELECT isbn, title, author FROM books WHERE LOWER(author) LIKE ?";
        List<Book> books = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + author.toLowerCase() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                books.add(new Book(rs.getString("isbn"), rs.getString("title"), rs.getString("author")));
            }
            return books;
        } catch (SQLException e) {
            throw new RuntimeException("Error searching books by author", e);
        }
    }
}
