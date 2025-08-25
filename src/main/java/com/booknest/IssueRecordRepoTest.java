package com.booknest;

import com.booknest.repository.MySQLIssueRecordRepository;

import java.time.LocalDate;

public class IssueRecordRepoTest {
    public static void main(String[] args) {
        MySQLIssueRecordRepository repo = new MySQLIssueRecordRepository();

        Book book = new Book("ISBN001", "Test Book", "Author A");
        Member member = new RegularMember("M001", "Alice Smith", "alice@example.com");

        IssueRecord record = new IssueRecord(book, member, LocalDate.now(), LocalDate.now().plusDays(14));

        // Add issue record
        repo.addIssueRecord(record);
        System.out.println("Issue record added.");

        // Check if book is issued
        boolean issued = repo.isBookIssued("ISBN001");
        System.out.println("Is book issued? " + issued);

        // Find issue record
        var found = repo.findByBookIsbnAndMemberId("ISBN001", "M001");
        System.out.println("Found record: " + (found.isPresent() ? "Yes" : "No"));

        // Remove issue record
        boolean removed = repo.removeIssueRecord(record);
        System.out.println("Issue record removed: " + removed);
    }
}
