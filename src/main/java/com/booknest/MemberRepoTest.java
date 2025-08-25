package com.booknest;

import com.booknest.repository.MySQLMemberRepository;
import com.booknest.repository.MemberRepository;

import java.util.List;
import java.util.Optional;

public class MemberRepoTest {
    public static void main(String[] args) {
        MemberRepository memberRepo = new MySQLMemberRepository();

        // Create a new member to add
        Member member = new RegularMember("M001", "Alice Smith", "alice@example.com");

        // Add member
        memberRepo.addMember(member);
        System.out.println("Member added: " + member.getName());

        // List all members
        List<Member> members = memberRepo.findAll();
        System.out.println("All members:");
        for (Member m : members) {
            System.out.println(m.getDetails());
        }

        // Find member by ID
        Optional<Member> found = memberRepo.findById("M001");
        if (found.isPresent()) {
            System.out.println("Found member by ID: " + found.get().getDetails());
        } else {
            System.out.println("Member with ID M001 not found.");
        }
    }
}
