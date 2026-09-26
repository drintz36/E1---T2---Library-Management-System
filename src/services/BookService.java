package services;

import models.Book;
import models.PhysicalBook;

import java.util.ArrayList;
import java.util.List;

public class BookService {

    // ─── Fields ───────────────────────────────────
    private List<Book> books;

    // ─── Constructor ──────────────────────────────
    public BookService() {
        this.books = new ArrayList<>();
    }

    // ─── Add Book ─────────────────────────────────
    public void addBook(Book book) {
        books.add(book);
        System.out.println("  ✅ Book added successfully!");
    }

    // ─── Remove Book ──────────────────────────────
    public void removeBook(String bookId) {
        Book book = findBookById(bookId);
        if (book != null) {
            books.remove(book);
            System.out.println("  ✅ Book removed successfully!");
        } else {
            System.out.println("  ❌ Book not found!");
        }
    }

    // ─── View All Books ───────────────────────────
    public void viewAllBooks() {
        System.out.println();
        if (books.isEmpty()) {
            System.out.println("  ❌ No books available!");
        } else {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║              ALL BOOKS               ║");
            System.out.println("╚══════════════════════════════════════╝");
            for (Book book : books) {
                book.displayInfo();
            }
        }
    }

    // ─── Search By Title ──────────────────────────
    public void searchByTitle(String title) {
        boolean found = false;
        System.out.println();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                book.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("  ❌ No book found with title: " + title);
        }
    }

    // ─── Search By Author ─────────────────────────
    public void searchByAuthor(String author) {
        boolean found = false;
        System.out.println();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                book.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("  ❌ No book found with author: " + author);
        }
    }

    // ─── Find Book By ID ──────────────────────────
    public Book findBookById(String bookId) {
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                return book;
            }
        }
        return null;
    }

    // ─── Get All Books ────────────────────────────
    public List<Book> getAllBooks() {
        return books;
    }

    // ─── Set All Books ────────────────────────────
    public void setBooks(List<Book> books) {
        this.books = books;
    }
}