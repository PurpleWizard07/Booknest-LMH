package com.booknest.repository;

import com.booknest.IssueRecord;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryIssueRecordRepository implements IssueRecordRepository {
    private final List<IssueRecord> records = new ArrayList<>();

    @Override
    public void addIssueRecord(IssueRecord record) {
        records.add(record);
    }

    @Override
    public boolean removeIssueRecord(IssueRecord record) {
        return records.remove(record);
    }

    @Override
    public Optional<IssueRecord> findByBookIsbnAndMemberId(String isbn, String memberId) {
        return records.stream()
                .filter(r -> r.getBook().getIsbn().equals(isbn) &&
                             r.getMember().getId().equals(memberId))
                .findFirst();
    }

    @Override
    public List<IssueRecord> findAll() {
        return new ArrayList<>(records);
    }

    @Override
    public boolean isBookIssued(String isbn) {
        return records.stream()
                .anyMatch(r -> r.getBook().getIsbn().equals(isbn));
    }
}
