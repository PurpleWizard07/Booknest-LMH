package com.booknest;

// Abstract base class for library members demonstrating abstraction
public abstract class Member {
    private String id;
    private String name;
    private String email;

    // Constructor to initialize Member
    public Member(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters and setters for encapsulated fields
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    // Abstract method for borrow limit to be defined by subclasses
    public abstract int getBorrowLimit();

    

    // Optional helper method to display member details
    public String getDetails() {
        return "ID: " + id + ", Name: " + name + ", Email: " + email;
    }

    protected abstract String getRolePermissions();
}
