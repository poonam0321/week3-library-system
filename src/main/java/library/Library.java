package library;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Library {

    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = FileHandler.loadBooks();
        this.members = FileHandler.loadMembers();
    }

    public void saveData() {
        FileHandler.saveBooks(books);
        FileHandler.saveMembers(members);
    }

    // --- Book Management ---

    public void addBook(Book book) {
        books.add(book);
        saveData();
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book findBookByIsbn(String isbn) {
        return books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    public List<Book> searchBooks(String query) {
        String lowerQuery = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lowerQuery) ||
                             b.getAuthor().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    // --- Member Management ---

    public void registerMember(Member member) {
        members.add(member);
        saveData();
    }

    public Member findMemberById(String id) {
        return members.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Member> getAllMembers() {
        return members;
    }

    // --- Borrowing Logic ---

    public boolean borrowBook(String bookIsbn, String memberId) {
        Book book = findBookByIsbn(bookIsbn);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("Error: Book not found.");
            return false;
        }
        if (member == null) {
            System.out.println("Error: Member not registered.");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("Error: Book already borrowed.");
            return false;
        }

        // Proceed to borrow
        book.setAvailable(false);
        book.setBorrowedBy(memberId);
        book.setDueDate(LocalDate.now().plusWeeks(2));

        member.borrowBook(bookIsbn);

        saveData();
        return true;
    }

    public boolean returnBook(String bookIsbn, String memberId) {
        Book book = findBookByIsbn(bookIsbn);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("Error: Book not found.");
            return false;
        }
        if (member == null) {
            System.out.println("Error: Member not registered.");
            return false;
        }
        if (book.isAvailable()) {
            System.out.println("Error: Book is not currently borrowed.");
            return false;
        }
        if (!book.getBorrowedBy().equals(memberId)) {
            System.out.println("Error: This book was borrowed by a different member.");
            return false;
        }

        // Proceed to return
        book.setAvailable(true);
        book.setBorrowedBy(null);
        book.setDueDate(null);

        member.returnBook(bookIsbn);

        saveData();
        return true;
    }

    // --- Statistics ---

    public void displayStats() {
        long totalBooks = books.size();
        long availableBooks = books.stream().filter(Book::isAvailable).count();
        long borrowedBooks = totalBooks - availableBooks;
        long overdueBooks = books.stream().filter(Book::isOverdue).count();
        long totalMembers = members.size();

        System.out.println("--- Library Statistics ---");
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("Overdue Books: " + overdueBooks);
        System.out.println("Registered Members: " + totalMembers);
    }
}
