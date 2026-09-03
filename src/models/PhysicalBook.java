package models;

public class PhysicalBook extends Book {

    // ─── Fields ───────────────────────────────────
    private String shelfNumber;
    private String condition;

    // ─── Constructor ──────────────────────────────
    public PhysicalBook(String bookId, String title, String author, String genre, int yearPublished, int quantity, String shelfNumber, String condition) {
        super(bookId, title, author, genre, yearPublished, quantity);
        this.shelfNumber = shelfNumber;
        this.condition = condition;
    }

    // ─── Getters ──────────────────────────────────
    public String getShelfNumber() {
        return shelfNumber;
    }

    public String getCondition() {
        return condition;
    }

    // ─── Setters ──────────────────────────────────
    public void setShelfNumber(String shelfNumber) {
        this.shelfNumber = shelfNumber;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    // ─── Override displayInfo ─────────────────────
    @Override
    public void displayInfo() {
        System.out.println("============================");
        System.out.println("      PHYSICAL BOOK INFO    ");
        System.out.println("============================");
        System.out.println("Book ID   : " + getBookId());
        System.out.println("Title     : " + getTitle());
        System.out.println("Author    : " + getAuthor());
        System.out.println("Genre     : " + getGenre());
        System.out.println("Year      : " + getYearPublished());
        System.out.println("Quantity  : " + getQuantity());
        System.out.println("Status    : " + (isAvailable() ? "Available ✅" : "Not Available ❌"));
        System.out.println("Shelf No  : " + shelfNumber);
        System.out.println("Condition : " + condition);
        System.out.println("============================");
    }
}