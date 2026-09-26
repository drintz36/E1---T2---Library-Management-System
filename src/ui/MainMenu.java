package ui;

import services.BookService;
import services.LibrarianService;
import services.MemberService;
import models.PhysicalBook;

import java.util.Scanner;

public class MainMenu {

    // ─── Fields ───────────────────────────────────
    private Scanner scanner;
    private BookService bookService;
    private LibrarianService librarianService;
    private MemberService memberService;

    // ─── Constructor ──────────────────────────────
    public MainMenu() {
        this.scanner          = new Scanner(System.in);
        this.bookService      = new BookService();
        this.librarianService = new LibrarianService();
        this.memberService    = new MemberService();
        loadDefaultBooks();
    }

    // ─── Default Books ────────────────────────────
    private void loadDefaultBooks() {
        bookService.addBook(new PhysicalBook(
                "B001",
                "The Great Gatsby",
                "F. Scott Fitzgerald",
                "Classic",
                1925,
                3,
                "A-01",
                "Good"
        ));
        bookService.addBook(new PhysicalBook(
                "B002",
                "Harry Potter",
                "J.K. Rowling",
                "Fantasy",
                1997,
                5,
                "A-02",
                "Good"
        ));
    }

    // ─── Start ────────────────────────────────────
    public void start() {
        boolean running = true;
        while (running) {
            printWelcome();
            int choice = getChoice();
            switch (choice) {
                case 1 -> handleRegister();
                case 2 -> handleLogin();
                case 3 -> {
                    System.out.println();
                    System.out.println("╔══════════════════════════════════════╗");
                    System.out.println("║      Thank you! Goodbye! 👋          ║");
                    System.out.println("╚══════════════════════════════════════╝");
                    running = false;
                }
                default -> System.out.println("  ❌ Invalid choice! Please try again.");
            }
        }
    }

    // ─── Print Welcome ────────────────────────────
    private void printWelcome() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       LIBRARY MANAGEMENT SYSTEM      ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  [1]  Register                       ║");
        System.out.println("║  [2]  Login                          ║");
        System.out.println("║  [3]  Exit                           ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  → Enter your choice: ");
    }

    // ─── Handle Register ──────────────────────────
    private void handleRegister() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            REGISTER AS               ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  [1]  Librarian                      ║");
        System.out.println("║  [2]  Member                         ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  → Enter your choice: ");
        int choice = getChoice();

        System.out.println();
        System.out.print("  Name     : ");
        String name = scanner.nextLine().trim();
        System.out.print("  Email    : ");
        String email = scanner.nextLine().trim();
        System.out.print("  Password : ");
        String password = scanner.nextLine().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            System.out.println("  ❌ All fields are required!");
            return;
        }

        switch (choice) {
            case 1 -> librarianService.register(name, email, password);
            case 2 -> memberService.register(name, email, password);
            default -> System.out.println("  ❌ Invalid choice!");
        }
    }

    // ─── Handle Login ─────────────────────────────
    private void handleLogin() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║              LOGIN AS                ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  [1]  Librarian                      ║");
        System.out.println("║  [2]  Member                         ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  → Enter your choice: ");
        int choice = getChoice();

        System.out.println();
        System.out.print("  Email    : ");
        String email = scanner.nextLine().trim();
        System.out.print("  Password : ");
        String password = scanner.nextLine().trim();

        if (email.isEmpty() || password.isEmpty()) {
            System.out.println("  ❌ Email and password are required!");
            return;
        }

        switch (choice) {
            case 1 -> {
                var librarian = librarianService.login(email, password);
                if (librarian != null) {
                    new LibrarianMenu(scanner, bookService, librarianService, memberService, librarian).start();
                }
            }
            case 2 -> {
                var member = memberService.login(email, password);
                if (member != null) {
                    new MemberMenu(scanner, bookService, memberService, member).start();
                }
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
}