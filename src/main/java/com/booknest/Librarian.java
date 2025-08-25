package com.booknest;

public class Librarian extends Member {
    public Librarian(String id, String name, String email) {
        super(id, name, email);
    }

    // Librarians have moderate permissions
    public String getRolePermissions() {
        return "Librarian: Can manage books and assist members.";
    }

    @Override
    public int getBorrowLimit() {
        return 10;  // Librarians borrow limit is moderate
    }
}
