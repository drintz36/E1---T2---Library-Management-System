package models;

public abstract class Book {

    // ─── Fields ───────────────────────────────────
    private String bookId;
    private String title;
    private String author;
    private String genre;
    private int yearPublished;
    private int quantity;
    private boolean isAvailable;

    // ─── Constructor ──────────────────────────────
    public Book(String bookId, String title, String author, String genre, int yearPublished, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.yearPublished = yearPublished;
        this.quantity = quantity;
        this.isAvailable = quantity > 0;
    }

    // ─── Getters ──────────────────────────────────
    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getYearPublished() {
        return yearPublished;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // ─── Setters ──────────────────────────────────
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setYearPublished(int yearPublished) {
        this.yearPublished = yearPublished;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.isAvailable = quantity > 0;
    }

    // ─── Abstract Method ──────────────────────────
    public abstract void displayInfo();
}