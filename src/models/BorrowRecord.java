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
        this.recordId = recordId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.borrowDate = LocalDate.now();
        this.returnDate = null;
        this.isReturned = false;
    }

    // ─── Getters ──────────────────────────────────
    public String getRecordId() {
        return recordId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return isReturned;
    }

    // ─── Return Method ────────────────────────────
    public void markAsReturned() {
        this.isReturned = true;
        this.returnDate = LocalDate.now();
    }

    // ─── Display Method ───────────────────────────
    public void displayRecord() {
        System.out.println("============================");
        System.out.println("       BORROW RECORD        ");
        System.out.println("============================");
        System.out.println("Record ID   : " + recordId);
        System.out.println("Member ID   : " + memberId);
        System.out.println("Book ID     : " + bookId);
        System.out.println("Book Title  : " + bookTitle);
        System.out.println("Borrow Date : " + borrowDate);
        System.out.println("Return Date : " + (returnDate != null ? returnDate : "Not Returned Yet"));
        System.out.println("Status      : " + (isReturned ? "Returned" : "Borrowing"));
        System.out.println("============================");
    }
}