package com.booknest.repository;

import com.booknest.IssueRecord;
import com.booknest.Book;
import com.booknest.Member;
import com.booknest.RegularMember;
import com.booknest.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MySQLIssueRecordRepository implements IssueRecordRepository {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public MySQLIssueRecordRepository() {
        this.bookRepository = new MySQLBookRepository();
        this.memberRepository = new MySQLMemberRepository();
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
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
    public void addIssueRecord(IssueRecord record) {
        String sql = "INSERT INTO issue_records (book_isbn, member_id, issue_date, due_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, record.getBook().getIsbn());
            ps.setString(2, record.getMember().getId());
            ps.setDate(3, Date.valueOf(record.getIssueDate()));
            ps.setDate(4, Date.valueOf(record.getDueDate()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting issue record", e);
        }
    }

    @Override
    public Optional<IssueRecord> findByBookIsbnAndMemberId(String isbn, String memberId) {
        String sql = "SELECT book_isbn, member_id, issue_date, due_date FROM issue_records WHERE book_isbn = ? AND member_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ps.setString(2, memberId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Fetch actual Book and Member objects from repositories
                Optional<Book> bookOpt = bookRepository.findByIsbn(rs.getString("book_isbn"));
                Optional<Member> memberOpt = memberRepository.findById(rs.getString("member_id"));
                
                if (bookOpt.isPresent() && memberOpt.isPresent()) {
                    IssueRecord record = new IssueRecord(
                        bookOpt.get(),
                        memberOpt.get(),
                        rs.getDate("issue_date").toLocalDate(),
                        rs.getDate("due_date").toLocalDate()
                    );
                    return Optional.of(record);
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding issue record", e);
        }
    }

    @Override
    public List<IssueRecord> findAll() {
        String sql = "SELECT book_isbn, member_id, issue_date, due_date FROM issue_records";
        List<IssueRecord> records = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String bookIsbn = rs.getString("book_isbn");
                String memberId = rs.getString("member_id");
                
                // Fetch actual Book and Member objects from repositories
                Optional<Book> bookOpt = bookRepository.findByIsbn(bookIsbn);
                Optional<Member> memberOpt = memberRepository.findById(memberId);
                
                if (bookOpt.isPresent() && memberOpt.isPresent()) {
                    records.add(new IssueRecord(
                        bookOpt.get(),
                        memberOpt.get(),
                        rs.getDate("issue_date").toLocalDate(),
                        rs.getDate("due_date").toLocalDate()
                    ));
                }
            }
            return records;
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving issue records", e);
        }
    }

    @Override
    public boolean removeIssueRecord(IssueRecord record) {
        String sql = "DELETE FROM issue_records WHERE book_isbn = ? AND member_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, record.getBook().getIsbn());
            ps.setString(2, record.getMember().getId());
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting issue record", e);
        }
    }

    @Override
    public boolean isBookIssued(String isbn) {
        String sql = "SELECT COUNT(*) FROM issue_records WHERE book_isbn = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException("Error checking book issued status", e);
        }
    }
}
