package com.booknest;

import java.time.LocalDate;

// Represents a record of a book issued to a member
public class IssueRecord {
    private Book book;
    private Member member;
    private LocalDate issueDate;
    private LocalDate dueDate;

    // Constructor to initialize all fields
    public IssueRecord(Book book, Member member, LocalDate issueDate, LocalDate dueDate) {
        this.book = book;
        this.member = member;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    // Getters
    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    // Check if the book is returned late (after due date)
    public boolean isLate() {
        return LocalDate.now().isAfter(dueDate);
    }
}
