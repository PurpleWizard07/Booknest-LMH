package com.booknest;

// Simple concrete subclass of abstract Member
public class RegularMember extends Member {

    public RegularMember(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public int getBorrowLimit() {
        return 5; // example fixed limit
    }

    @Override
    protected String getRolePermissions() {
        return "Regular member permissions";
    }
}
