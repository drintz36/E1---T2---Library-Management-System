package ui;

import models.Book;
import models.Member;
import services.BookService;
import services.MemberService;

import java.util.Scanner;

public class MemberMenu {

    // ─── Fields ───────────────────────────────────
    private Scanner scanner;
    private BookService bookService;
    private MemberService memberService;
    private Member member;

    // ─── Constructor ──────────────────────────────
    public MemberMenu(Scanner scanner, BookService bookService, MemberService memberService, Member member) {
        this.scanner = scanner;
        this.bookService = bookService;
        this.memberService = memberService;
        this.member = member;
    }

    // ─── Start Member Menu ────────────────────────
    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getChoice();
            switch (choice) {
                case 1 -> bookService.viewAllBooks();
                case 2 -> handleSearchBook();
                case 3 -> handleBorrowBook();
                case 4 -> handleReturnBook();
                case 5 -> memberService.viewMyHistory(member);
                case 6 -> {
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
        System.out.println("       👤 MEMBER MENU       ");
        System.out.println("============================");
        System.out.println("Welcome, " + member.getName() + "!");
        System.out.println("----------------------------");
        System.out.println("1. View All Books");
        System.out.println("2. Search Book");
        System.out.println("3. Borrow Book");
        System.out.println("4. Return Book");
        System.out.println("5. View My Borrow History");
        System.out.println("6. Logout");
        System.out.println("============================");
        System.out.print("Enter your choice: ");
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
                System.out.print("Enter Title : ");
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

    // ─── Handle Borrow Book ───────────────────────
    private void handleBorrowBook() {
        System.out.println("============================");
        System.out.println("       BORROW BOOK          ");
        System.out.println("============================");
        bookService.viewAllBooks();
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();

        Book book = bookService.findBookById(bookId);
        if (book == null) {
            System.out.println("❌ Book not found!");
            return;
        }
        memberService.borrowBook(member, book);
    }

    // ─── Handle Return Book ───────────────────────
    private void handleReturnBook() {
        System.out.println("============================");
        System.out.println("       RETURN BOOK          ");
        System.out.println("============================");
        memberService.viewMyHistory(member);
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();

        Book book = bookService.findBookById(bookId);
        if (book == null) {
            System.out.println("❌ Book not found!");
            return;
        }
        memberService.returnBook(member, book);
    }

    // ─── Get Choice ───────────────────────────────
    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}