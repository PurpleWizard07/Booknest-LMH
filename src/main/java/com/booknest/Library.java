package com.booknest;

import com.booknest.repository.BookRepository;
import com.booknest.repository.MemberRepository;
import com.booknest.repository.MySQLBookRepository;
import com.booknest.repository.MySQLIssueRecordRepository;
import com.booknest.repository.MySQLMemberRepository;
import com.booknest.repository.IssueRecordRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

// Library class manages books, members, and issued records
public class Library {
    private BookRepository bookRepository;         // Repository for books
    private MemberRepository memberRepository;     // Repository for members
    private IssueRecordRepository issueRecordRepository; // Repository for issue records

    public Library() {
        this.bookRepository = new MySQLBookRepository();       // Use in-memory book repo
        this.memberRepository = new MySQLMemberRepository();     // Use in-memory member repo
        this.issueRecordRepository = new MySQLIssueRecordRepository(); // Use in-memory issue repo
    }

    // Book methods delegate to BookRepository
    public void addBook(Book book) {
        bookRepository.addBook(book);
    }

    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> findBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    public boolean updateBook(String isbn, String newTitle, String newAuthor) {
        return bookRepository.updateBook(isbn, newTitle, newAuthor);
    }

    public boolean deleteBook(String isbn) {
        return bookRepository.deleteBook(isbn);
    }

    public List<Book> searchBooksByTitle(String titleQuery) {
        return bookRepository.findByTitle(titleQuery);
    }

    public List<Book> searchBooksByAuthor(String authorQuery) {
        return bookRepository.findByAuthor(authorQuery);
    }

    // Member methods delegate to MemberRepository
    public void addMember(Member member) {
        memberRepository.addMember(member);
    }

    public List<Member> listMembers() {
        return memberRepository.findAll();
    }

    public Optional<Member> findMemberById(String id) {
        return memberRepository.findById(id);
    }

    // Issue a book to a member if possible
    public boolean issueBook(String isbn, String memberId) {
        Optional<Book> optBook = findBookByIsbn(isbn);
        Optional<Member> optMember = findMemberById(memberId);

        if (optBook.isEmpty() || optMember.isEmpty()) {
            return false; // Book or member not found
        }

        if (issueRecordRepository.isBookIssued(isbn)) {
            return false; // Book is already issued
        }

        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(14);

        IssueRecord newRecord = new IssueRecord(optBook.get(), optMember.get(), issueDate, dueDate);
        issueRecordRepository.addIssueRecord(newRecord);

        return true;
    }

    // Return a book and calculate fine if late; returns fine amount (0 if no fine), or -1 if not found
    public long returnBook(String isbn, String memberId) {
        Optional<IssueRecord> optRecord = issueRecordRepository.findByBookIsbnAndMemberId(isbn, memberId);

        if (optRecord.isEmpty()) {
            return -1; // No matching issue record found
        }

        IssueRecord record = optRecord.get();

        LocalDate today = LocalDate.now();
        long daysLate = ChronoUnit.DAYS.between(record.getDueDate(), today);
        long fine = 0;

        if (daysLate > 0) {
            fine = daysLate * 5; // ₹5 per day late
        }

        issueRecordRepository.removeIssueRecord(record);

        return fine;
    }

        // Export all books as CSV and save to given filename
    public boolean exportBooksToCSV(String filename) {
        List<Book> books = listBooks();
        try (FileWriter writer = new FileWriter(filename)) {
            // Write CSV header
            writer.write("ISBN,Title,Author\n");

            // Write each book as a CSV line
            for (Book book : books) {
                writer.write(String.format("\"%s\",\"%s\",\"%s\"\n",
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor()));
            }
            return true; // success
        } catch (IOException e) {
            System.err.println("Error writing CSV: " + e.getMessage());
            return false; // failure
        }
    }
}
