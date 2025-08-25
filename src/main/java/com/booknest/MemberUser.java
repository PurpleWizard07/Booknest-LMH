package com.booknest;

public class MemberUser extends Member {
    public MemberUser(String id, String name, String email) {
        super(id, name, email);
    }

    // Regular member permissions
    public String getRolePermissions() {
        return "Member: Can borrow books within limits.";
    }

    @Override
    public int getBorrowLimit() {
        return 5;  // Regular members have smallest borrow limit
    }
}
