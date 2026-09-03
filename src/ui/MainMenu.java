package ui;

import services.BookService;
import services.LibrarianService;
import services.MemberService;

import java.util.Scanner;

public class MainMenu {

    // ─── Fields ───────────────────────────────────
    private Scanner scanner;
    private BookService bookService;
    private LibrarianService librarianService;
    private MemberService memberService;

    // ─── Constructor ──────────────────────────────
    public MainMenu() {
        this.scanner = new Scanner(System.in);
        this.bookService = new BookService();
        this.librarianService = new LibrarianService();
        this.memberService = new MemberService();
    }

    // ─── Start Main Menu ──────────────────────────
    public void start() {
        boolean running = true;
        while (running) {
            printWelcome();
            int choice = getChoice();
            switch (choice) {
                case 1 -> handleRegister();
                case 2 -> handleLogin();
                case 3 -> {
                    System.out.println("============================");
                    System.out.println("   Thank you! Goodbye! 👋   ");
                    System.out.println("============================");
                    running = false;
                }
                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }

    // ─── Print Welcome Screen ─────────────────────
    private void printWelcome() {
        System.out.println("============================");
        System.out.println("   📚 LIBRARY SYSTEM 📚    ");
        System.out.println("============================");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("============================");
        System.out.print("Enter your choice: ");
    }

    // ─── Handle Register ──────────────────────────
    private void handleRegister() {
        System.out.println("============================");
        System.out.println("       REGISTER AS          ");
        System.out.println("============================");
        System.out.println("1. Librarian");
        System.out.println("2. Member");
        System.out.println("============================");
        System.out.print("Enter your choice: ");
        int choice = getChoice();

        System.out.print("Enter Name     : ");
        String name = scanner.nextLine();
        System.out.print("Enter Email    : ");
        String email = scanner.nextLine();
        System.out.print("Enter Password : ");
        String password = scanner.nextLine();

        switch (choice) {
            case 1 -> librarianService.register(name, email, password);
            case 2 -> memberService.register(name, email, password);
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ─── Handle Login ─────────────────────────────
    private void handleLogin() {
        System.out.println("============================");
        System.out.println("         LOGIN AS           ");
        System.out.println("============================");
        System.out.println("1. Librarian");
        System.out.println("2. Member");
        System.out.println("============================");
        System.out.print("Enter your choice: ");
        int choice = getChoice();

        System.out.print("Enter Email    : ");
        String email = scanner.nextLine();
        System.out.print("Enter Password : ");
        String password = scanner.nextLine();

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
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ─── Get Choice ───────────────────────────────
    private int getChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}