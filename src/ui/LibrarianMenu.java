package ui;

import models.Librarian;
import models.PhysicalBook;
import services.BookService;
import services.LibrarianService;
import services.MemberService;

import java.util.Scanner;

public class LibrarianMenu {

    // ─── Fields ───────────────────────────────────
    private Scanner scanner;
    private BookService bookService;
    private LibrarianService librarianService;
    private MemberService memberService;
    private Librarian librarian;

    // ─── Constructor ──────────────────────────────
    public LibrarianMenu(Scanner scanner, BookService bookService, LibrarianService librarianService, MemberService memberService, Librarian librarian) {
        this.scanner          = scanner;
        this.bookService      = bookService;
        this.librarianService = librarianService;
        this.memberService    = memberService;
        this.librarian        = librarian;
    }

    // ─── Start ────────────────────────────────────
    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getChoice();
            switch (choice) {
                case 1 -> handleAddBook();
                case 2 -> handleRemoveBook();
                case 3 -> bookService.viewAllBooks();
                case 4 -> handleSearchBook();
                case 5 -> memberService.viewAllBorrowRecords();
                case 6 -> {
                    System.out.println("  ✅ Logged out successfully!");
                    running = false;
                }
                default -> System.out.println("  ❌ Invalid choice! Please try again.");
            }
        }
    }

    // ─── Print Menu ───────────────────────────────
    private void printMenu() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║          LIBRARIAN DASHBOARD         ║");
        System.out.println("║  Staff : " + String.format("%-28s", librarian.getName()) + "║");
        System.out.println("║  ID    : " + String.format("%-28s", librarian.getStaffId()) + "║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  [1]  Add Book                       ║");
        System.out.println("║  [2]  Remove Book                    ║");
        System.out.println("║  [3]  View All Books                 ║");
        System.out.println("║  [4]  Search Book                    ║");
        System.out.println("║  [5]  View All Borrow Records        ║");
        System.out.println("║  [6]  Logout                         ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  → Enter your choice: ");
    }

    // ─── Handle Add Book ──────────────────────────
    private void handleAddBook() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            ADD NEW BOOK              ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  → Enter Book ID     : ");
        String bookId = scanner.nextLine().trim();
        System.out.print("  → Enter Title       : ");
        String title = scanner.nextLine().trim();
        System.out.print("  → Enter Author      : ");
        String author = scanner.nextLine().trim();
        System.out.print("  → Enter Genre       : ");
        String genre = scanner.nextLine().trim();
        System.out.print("  → Enter Year        : ");
        int year = getIntInput();
        System.out.print("  → Enter Quantity    : ");
        int quantity = getIntInput();
        System.out.print("  → Enter Shelf Number: ");
        String shelfNumber = scanner.nextLine().trim();
        System.out.print("  → Enter Condition   : ");
        String condition = scanner.nextLine().trim();

        bookService.addBook(new PhysicalBook(
                bookId, title, author,
                genre, year, quantity,
                shelfNumber, condition
        ));
    }

    // ─── Handle Remove Book ───────────────────────
    private void handleRemoveBook() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            REMOVE BOOK               ║");
        System.out.println("╚══════════════════════════════════════╝");
        bookService.viewAllBooks();
        System.out.print("  → Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        bookService.removeBook(bookId);
    }

    // ─── Handle Search Book ───────────────────────
    private void handleSearchBook() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            SEARCH BOOK               ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  [1]  Search by Title                ║");
        System.out.println("║  [2]  Search by Author               ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  → Enter your choice: ");
        int choice = getChoice();

        switch (choice) {
            case 1 -> {
                System.out.print("  → Enter Title : ");
                String title = scanner.nextLine().trim();
                bookService.searchByTitle(title);
            }
            case 2 -> {
                System.out.print("  → Enter Author: ");
                String author = scanner.nextLine().trim();
                bookService.searchByAuthor(author);
            }
            default -> System.out.println("  ❌ Invalid choice!");
        }
    }

    // ─── Get Choice ───────────────────────────────
    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ─── Get Int Input ────────────────────────────
    private int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  ❌ Invalid input! Setting to 0.");
            return 0;
        }
    }
}