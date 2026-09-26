package models;

import java.time.LocalDate;

public class BorrowRecord {

    // ─── Fields ───────────────────────────────────
    private String recordId;
    private String memberId;
    private String bookId;
    private String bookTitle;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private boolean isReturned;

    // ─── Constructor ──────────────────────────────
    public BorrowRecord(String recordId, String memberId, String bookId, String bookTitle) {
        this.recordId  = recordId;
        this.memberId  = memberId;
        this.bookId    = bookId;
        this.bookTitle = bookTitle;
        this.borrowDate = LocalDate.now();
        this.returnDate = null;
        this.isReturned = false;
    }

    // ─── Getters ──────────────────────────────────
    public String getRecordId()    { return recordId; }
    public String getMemberId()    { return memberId; }
    public String getBookId()      { return bookId; }
    public String getBookTitle()   { return bookTitle; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isReturned()    { return isReturned; }

    // ─── Mark As Returned ─────────────────────────
    public void markAsReturned() {
        this.isReturned = true;
        this.returnDate = LocalDate.now();
    }

    // ─── Display Record ───────────────────────────
    public void displayRecord() {
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │           BORROW RECORD             │");
        System.out.println("  ├─────────────────────────────────────┤");
        System.out.printf( "  │  Record ID  : %-22s │%n", recordId);
        System.out.printf( "  │  Member ID  : %-22s │%n", memberId);
        System.out.printf( "  │  Book ID    : %-22s │%n", bookId);
        System.out.printf( "  │  Book Title : %-22s │%n", bookTitle);
        System.out.printf( "  │  Borrow     : %-22s │%n", borrowDate);
        System.out.printf( "  │  Return     : %-22s │%n", returnDate != null ? returnDate : "Not Returned Yet");
        System.out.printf( "  │  Status     : %-22s │%n", isReturned ? "Returned ✅" : "Borrowing ❌");
        System.out.println("  └─────────────────────────────────────┘");
    }
}