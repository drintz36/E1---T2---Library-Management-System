package models;

import java.util.ArrayList;
import java.util.List;

public class Member extends Person {

    // ─── Fields ───────────────────────────────────
    private String memberId;
    private List<BorrowRecord> borrowHistory;

    // ─── Constructor ──────────────────────────────
    public Member(String id, String name, String email, String password, String memberId) {
        super(id, name, email, password);
        this.memberId = memberId;
        this.borrowHistory = new ArrayList<>();
    }

    // ─── Getters & Setters ────────────────────────
    public String getMemberId()                  { return memberId; }
    public void setMemberId(String memberId)     { this.memberId = memberId; }
    public List<BorrowRecord> getBorrowHistory() { return borrowHistory; }

    // ─── Add Borrow Record ────────────────────────
    public void addBorrowRecord(BorrowRecord record) {
        borrowHistory.add(record);
    }

    // ─── Override displayInfo ─────────────────────
    @Override
    public void displayInfo() {
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │           MEMBER INFORMATION        │");
        System.out.println("  ├─────────────────────────────────────┤");
        System.out.printf( "  │  Member ID : %-23s │%n", memberId);
        System.out.printf( "  │  Name      : %-23s │%n", getName());
        System.out.printf( "  │  Email     : %-23s │%n", getEmail());
        System.out.printf( "  │  Borrowed  : %-23s │%n", borrowHistory.size() + " book(s)");
        System.out.println("  └─────────────────────────────────────┘");
    }
}