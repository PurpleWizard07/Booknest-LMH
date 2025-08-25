package com.booknest;

/**
 * Student class representing a student member of the library
 * Students have borrowing privileges and specific permissions
 */
public class Student extends Member {
    
    private String studentId;
    private String department;
    
    public Student(String id, String name, String email) {
        super(id, name, email);
        this.studentId = id;
    }
    
    public Student(String id, String name, String email, String department) {
        super(id, name, email);
        this.studentId = id;
        this.department = department;
    }

    @Override
    public int getBorrowLimit() {
        return 5;  // Students can borrow up to 5 books
    }

    @Override
    protected String getRolePermissions() {
        return "Student permissions: Borrow books, Access study materials, Reserve books";
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    @Override
    public String getDetails() {
        String baseDetails = super.getDetails();
        if (department != null && !department.isEmpty()) {
            return baseDetails + ", Department: " + department + ", Type: Student";
        }
        return baseDetails + ", Type: Student";
    }
}
