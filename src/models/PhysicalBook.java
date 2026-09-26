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

    // ─── Getters & Setters ────────────────────────
    public String getShelfNumber()              { return shelfNumber; }
    public String getCondition()                { return condition; }
    public void setShelfNumber(String shelfNumber) { this.shelfNumber = shelfNumber; }
    public void setCondition(String condition)  { this.condition = condition; }

    // ─── Override displayInfo ─────────────────────
    @Override
    public void displayInfo() {
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │           BOOK INFORMATION          │");
        System.out.println("  ├─────────────────────────────────────┤");
        System.out.printf( "  │  ID       : %-24s │%n", getBookId());
        System.out.printf( "  │  Title    : %-24s │%n", getTitle());
        System.out.printf( "  │  Author   : %-24s │%n", getAuthor());
        System.out.printf( "  │  Genre    : %-24s │%n", getGenre());
        System.out.printf( "  │  Year     : %-24s │%n", getYearPublished());
        System.out.printf( "  │  Quantity : %-24s │%n", getQuantity());
        System.out.printf( "  │  Shelf    : %-24s │%n", getShelfNumber());
        System.out.printf( "  │  Status   : %-24s │%n", isAvailable() ? "Available ✅" : "Not Available ❌");
        System.out.println("  └─────────────────────────────────────┘");
    }
}