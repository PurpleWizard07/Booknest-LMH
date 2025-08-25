package com.booknest;

import java.util.Scanner;

public class App {

    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to BookNest Library Resource Management!");

        boolean running = true;
        while (running) {
            showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    listBooks();
                    break;
                case "3":
                    addMember();
                    break;
                case "4":
                    listMembers();
                    break;
                case "5":
                    issueBook();
                    break;
                case "6":
                    returnBook();
                    break;
                case "7":  // <-- New CSV Export option
                    exportBooksCSV();
                    break;
                case "0":
                    System.out.println("Exiting BookNest. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("1. Add Book");
        System.out.println("2. List Books");
        System.out.println("3. Add Member");
        System.out.println("4. List Members");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Export Books to CSV"); // <-- Show CSV option
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    private static void addBook() {
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        if (!isValidIsbn(isbn)) {
            System.out.println("Invalid ISBN format. Please enter a valid ISBN.");
            return;
        }
        
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        
        if (!isValidTitle(title)) {
            System.out.println("Invalid title. Title cannot be empty.");
            return;
        }
        
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        
        if (!isValidAuthor(author)) {
            System.out.println("Invalid author name. Author cannot be empty.");
            return;
        }

        Book book = new Book(isbn, title, author);
        library.addBook(book);
        System.out.println("Book added successfully.");
    }

    private static void listBooks() {
        var books = library.listBooks();
        if (books.isEmpty()) {
            System.out.println("No books found.");
        } else {
            System.out.println("Books in library:");
            for (Book b : books) {
                System.out.printf("ISBN: %s, Title: %s, Author: %s%n", b.getIsbn(), b.getTitle(), b.getAuthor());
            }
        }
    }

    private static void addMember() {
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine().trim();
        
        if (!isValidMemberId(id)) {
            System.out.println("Invalid Member ID. ID cannot be empty.");
            return;
        }
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        
        if (!isValidName(name)) {
            System.out.println("Invalid name. Name cannot be empty.");
            return;
        }
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        
        if (!isValidEmail(email)) {
            System.out.println("Invalid email format. Please enter a valid email.");
            return;
        }

        Member member = new RegularMember(id, name, email);
        library.addMember(member);
        System.out.println("Member added successfully.");
    }

    private static void listMembers() {
        var members = library.listMembers();
        if (members.isEmpty()) {
            System.out.println("No members found.");
        } else {
            System.out.println("Members:");
            for (Member m : members) {
                System.out.println(m.getDetails());
            }
        }
    }

    private static void issueBook() {
        System.out.print("Enter ISBN to issue: ");
        String isbn = scanner.nextLine().trim();
        
        if (!isValidIsbn(isbn)) {
            System.out.println("Invalid ISBN format.");
            return;
        }
        
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        
        if (!isValidMemberId(memberId)) {
            System.out.println("Invalid Member ID.");
            return;
        }

        boolean success = library.issueBook(isbn, memberId);
        if (success) {
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Failed to issue book. Check if book is available and member exists.");
        }
    }

    private static void returnBook() {
        System.out.print("Enter ISBN to return: ");
        String isbn = scanner.nextLine().trim();
        
        if (!isValidIsbn(isbn)) {
            System.out.println("Invalid ISBN format.");
            return;
        }
        
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        
        if (!isValidMemberId(memberId)) {
            System.out.println("Invalid Member ID.");
            return;
        }

        long fine = library.returnBook(isbn, memberId);
        if (fine == -1) {
            System.out.println("No matching issued book record found.");
        } else if (fine == 0) {
            System.out.println("Book returned on time. No fine.");
        } else {
            System.out.printf("Book returned late. Fine due: ₹%d%n", fine);
        }
    }

    // New method for CSV export interaction
    private static void exportBooksCSV() {
        System.out.print("Enter filename to save CSV (e.g., books.csv): ");
        String filename = scanner.nextLine().trim();
        
        if (!isValidFilename(filename)) {
            System.out.println("Invalid filename. Please enter a valid filename with .csv extension.");
            return;
        }
        
        if (library.exportBooksToCSV(filename)) {
            System.out.println("Books exported successfully to " + filename);
        } else {
            System.out.println("Failed to export books.");
        }
    }

    // Input validation methods
    private static boolean isValidIsbn(String isbn) {
        return isbn != null && !isbn.trim().isEmpty() && isbn.trim().length() <= 20;
    }

    private static boolean isValidTitle(String title) {
        return title != null && !title.trim().isEmpty() && title.trim().length() <= 255;
    }

    private static boolean isValidAuthor(String author) {
        return author != null && !author.trim().isEmpty() && author.trim().length() <= 255;
    }

    private static boolean isValidMemberId(String id) {
        return id != null && !id.trim().isEmpty() && id.trim().length() <= 50;
    }

    private static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.trim().length() <= 255;
    }

    private static boolean isValidEmail(String email) {
        return email != null && !email.trim().isEmpty() && 
               email.trim().contains("@") && email.trim().contains(".");
    }

    private static boolean isValidFilename(String filename) {
        return filename != null && !filename.trim().isEmpty() && 
               filename.trim().toLowerCase().endsWith(".csv");
    }
}
