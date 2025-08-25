package com.booknest;

public class Admin extends Member {
    public Admin(String id, String name, String email) {
        super(id, name, email);
    }

    // Admins have highest permission level
    public String getRolePermissions() {
        return "Admin: Full access including user management and system settings.";
    }

    @Override
    public int getBorrowLimit() {
        return 20;  // Admins can borrow many books
    }
}
