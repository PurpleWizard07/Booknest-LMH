package com.booknest.repository;

import com.booknest.IssueRecord;
import java.util.List;
import java.util.Optional;

public interface IssueRecordRepository {
    void addIssueRecord(IssueRecord record);
    boolean removeIssueRecord(IssueRecord record);
    Optional<IssueRecord> findByBookIsbnAndMemberId(String isbn, String memberId);
    List<IssueRecord> findAll();
    boolean isBookIssued(String isbn);
}
