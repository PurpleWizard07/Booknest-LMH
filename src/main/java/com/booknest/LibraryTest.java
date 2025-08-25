package com.booknest;

public class LibraryTest {
    public static void main(String[] args) {
        Library lib = new Library();

        // Add books
        lib.addBook(new Book("123", "Java Basics", "Author A"));
        lib.addBook(new Book("456", "OOP Concepts", "Author B"));

        // Add members
        Member student = new Student("s1", "Student One", "student1@example.com");
        Member faculty = new Faculty("f1", "Faculty One", "faculty1@example.com");
        lib.addMember(student);
        lib.addMember(faculty);

        // List books and members
        System.out.println("Books:");
        lib.listBooks().forEach(System.out::println);
        System.out.println("Members:");
        lib.listMembers().forEach(System.out::println);

        // Issue and return book
        System.out.println("Issue book 123 to s1: " + lib.issueBook("123", "s1"));
        System.out.println("Issue book 123 to f1 (should fail): " + lib.issueBook("123", "f1"));
        long fine = lib.returnBook("123", "s1");
        System.out.println("Return book 123 by s1, fine: ₹" + fine);

        // Search by title
        System.out.println("Search by title 'Java':");
        lib.searchBooksByTitle("Java").forEach(System.out::println);
    }
}
