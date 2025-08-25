package com.booknest;

/**
 * Faculty class representing a faculty member of the library
 * Faculty have extended borrowing privileges and special permissions
 */
public class Faculty extends Member {
    
    private String facultyId;
    private String department;
    private String designation;
    
    public Faculty(String id, String name, String email) {
        super(id, name, email);
        this.facultyId = id;
    }
    
    public Faculty(String id, String name, String email, String department, String designation) {
        super(id, name, email);
        this.facultyId = id;
        this.department = department;
        this.designation = designation;
    }

    @Override
    public int getBorrowLimit() {
        return 10;  // Faculty can borrow up to 10 books
    }

    @Override
    protected String getRolePermissions() {
        return "Faculty permissions: Extended borrowing, Access to restricted materials, Priority reservations";
    }
    
    public String getFacultyId() {
        return facultyId;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getDesignation() {
        return designation;
    }
    
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    
    @Override
    public String getDetails() {
        String baseDetails = super.getDetails();
        StringBuilder details = new StringBuilder(baseDetails);
        if (department != null && !department.isEmpty()) {
            details.append(", Department: ").append(department);
        }
        if (designation != null && !designation.isEmpty()) {
            details.append(", Designation: ").append(designation);
        }
        details.append(", Type: Faculty");
        return details.toString();
    }
}
