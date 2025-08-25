package com.booknest.repository;

import com.booknest.Member;
import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    void addMember(Member member);
    Optional<Member> findById(String id);
    List<Member> findAll();
}
