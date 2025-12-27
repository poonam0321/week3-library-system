package library;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-load data is handled in Library constructor.

        while (true) {
            printMenu();
            int choice = -1;
            try {
                System.out.print("Enter choice: ");
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Consume bad input
                continue;
            }

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    registerMember();
                    break;
                case 5:
                    borrowBook();
                    break;
                case 6:
                    returnBook();
                    break;
                case 7:
                    library.displayStats();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    library.saveData(); // Ensure data is saved on exit
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
            System.out.println(); // Spacing
        }
    }

    private static void printMenu() {
        System.out.println("--- LIBRARY MANAGEMENT SYSTEM ---");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Register Member");
        System.out.println("5. Borrow Book");
        System.out.println("6. Return Book");
        System.out.println("7. View Library Statistics");
        System.out.println("8. Exit");
    }

    private static void addBook() {
        System.out.println("--- Add Book ---");
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        
        int year = 0;
        boolean validYear = false;
        while (!validYear) {
            System.out.print("Enter Year: ");
            try {
                year = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                validYear = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid year. Please enter a number.");
                scanner.nextLine();
            }
        }

        Book book = new Book(isbn, title, author, year);
        library.addBook(book);
        System.out.println("Book added successfully.");
    }

    private static void viewAllBooks() {
        System.out.println("--- All Books ---");
        List<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            System.out.println("Total Books: " + books.size());
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    private static void searchBook() {
        System.out.print("Enter Title or Author to search: ");
        String query = scanner.nextLine();
        List<Book> results = library.searchBooks(query);
        
        System.out.println("--- Search Results ---");
        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            for (Book book : results) {
                System.out.println(book);
            }
        }
    }

    private static void registerMember() {
        System.out.println("--- Register Member ---");
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        Member member = new Member(id, name);
        library.registerMember(member);
        System.out.println("Member registered successfully.");
    }

    private static void borrowBook() {
        System.out.println("--- Borrow Book ---");
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();

        if (library.borrowBook(isbn, memberId)) {
            System.out.println("Book borrowed successfully.");
        }
    }

    private static void returnBook() {
        System.out.println("--- Return Book ---");
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();

        if (library.returnBook(isbn, memberId)) {
            System.out.println("Book returned successfully.");
        }
    }
}
