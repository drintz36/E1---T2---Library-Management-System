package ui;

import models.Book;
import models.EBook;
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
        this.scanner = scanner;
        this.bookService = bookService;
        this.librarianService = librarianService;
        this.memberService = memberService;
        this.librarian = librarian;
    }

    // ─── Start Librarian Menu ─────────────────────
    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getChoice();
            switch (choice) {
                case 1 -> handleAddBook();
                case 2 -> handleRemoveBook();
                case 3 -> handleEditBook();
                case 4 -> bookService.viewAllBooks();
                case 5 -> handleSearchBook();
                case 6 -> memberService.viewAllMembers();
                case 7 -> memberService.viewAllBorrowRecords();
                case 8 -> {
                    System.out.println("✅ Logged out successfully!");
                    running = false;
                }
                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }

    // ─── Print Menu ───────────────────────────────
    private void printMenu() {
        System.out.println("============================");
        System.out.println("    👨‍💼 LIBRARIAN MENU      ");
        System.out.println("============================");
        System.out.println("Welcome, " + librarian.getName() + "!");
        System.out.println("----------------------------");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Edit Book");
        System.out.println("4. View All Books");
        System.out.println("5. Search Book");
        System.out.println("6. View All Members");
        System.out.println("7. View All Borrow Records");
        System.out.println("8. Logout");
        System.out.println("============================");
        System.out.print("Enter your choice: ");
    }

    // ─── Handle Add Book ──────────────────────────
    private void handleAddBook() {
        System.out.println("============================");
        System.out.println("       ADD NEW BOOK         ");
        System.out.println("============================");
        System.out.println("1. Physical Book");
        System.out.println("2. EBook");
        System.out.println("============================");
        System.out.print("Enter your choice: ");
        int type = getChoice();

        System.out.print("Enter Book ID     : ");
        String bookId = scanner.nextLine();
        System.out.print("Enter Title       : ");
        String title = scanner.nextLine();
        System.out.print("Enter Author      : ");
        String author = scanner.nextLine();
        System.out.print("Enter Genre       : ");
        String genre = scanner.nextLine();
        System.out.print("Enter Year        : ");
        int year = getIntInput();
        System.out.print("Enter Quantity    : ");
        int quantity = getIntInput();

        switch (type) {
            case 1 -> {
                System.out.print("Enter Shelf Number: ");
                String shelfNumber = scanner.nextLine();
                System.out.print("Enter Condition   : ");
                String condition = scanner.nextLine();
                bookService.addBook(new PhysicalBook(bookId, title, author, genre, year, quantity, shelfNumber, condition));
            }
            case 2 -> {
                System.out.print("Enter File Format : ");
                String fileFormat = scanner.nextLine();
                System.out.print("Enter Download Link: ");
                String downloadLink = scanner.nextLine();
                bookService.addBook(new EBook(bookId, title, author, genre, year, quantity, fileFormat, downloadLink));
            }
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ─── Handle Remove Book ───────────────────────
    private void handleRemoveBook() {
        System.out.println("============================");
        System.out.println("       REMOVE BOOK          ");
        System.out.println("============================");
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();
        bookService.removeBook(bookId);
    }

    // ─── Handle Edit Book ─────────────────────────
    private void handleEditBook() {
        System.out.println("============================");
        System.out.println("        EDIT BOOK           ");
        System.out.println("============================");
        System.out.print("Enter Book ID     : ");
        String bookId = scanner.nextLine();

        Book book = bookService.findBookById(bookId);
        if (book == null) {
            System.out.println("❌ Book not found!");
            return;
        }

        System.out.println("Leave blank to keep current value.");
        System.out.print("Enter New Title  [" + book.getTitle() + "]: ");
        String title = scanner.nextLine();
        if (title.isBlank()) title = book.getTitle();

        System.out.print("Enter New Author [" + book.getAuthor() + "]: ");
        String author = scanner.nextLine();
        if (author.isBlank()) author = book.getAuthor();

        System.out.print("Enter New Genre  [" + book.getGenre() + "]: ");
        String genre = scanner.nextLine();
        if (genre.isBlank()) genre = book.getGenre();

        System.out.print("Enter New Year   [" + book.getYearPublished() + "]: ");
        String yearInput = scanner.nextLine();
        int year = yearInput.isBlank() ? book.getYearPublished() : Integer.parseInt(yearInput);

        System.out.print("Enter New Qty    [" + book.getQuantity() + "]: ");
        String qtyInput = scanner.nextLine();
        int quantity = qtyInput.isBlank() ? book.getQuantity() : Integer.parseInt(qtyInput);

        bookService.editBook(bookId, title, author, genre, year, quantity);
    }

    // ─── Handle Search Book ───────────────────────
    private void handleSearchBook() {
        System.out.println("============================");
        System.out.println("       SEARCH BOOK          ");
        System.out.println("============================");
        System.out.println("1. Search by Title");
        System.out.println("2. Search by Author");
        System.out.println("============================");
        System.out.print("Enter your choice: ");
        int choice = getChoice();

        switch (choice) {
            case 1 -> {
                System.out.print("Enter Title: ");
                String title = scanner.nextLine();
                bookService.searchByTitle(title);
            }
            case 2 -> {
                System.out.print("Enter Author: ");
                String author = scanner.nextLine();
                bookService.searchByAuthor(author);
            }
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ─── Get Choice ───────────────────────────────
    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ─── Get Int Input ────────────────────────────
    private int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input! Setting to 0.");
            return 0;
        }
    }
}