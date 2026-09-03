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

    // ─── Getter ───────────────────────────────────
    public String getMemberId() {
        return memberId;
    }

    public List<BorrowRecord> getBorrowHistory() {
        return borrowHistory;
    }

    // ─── Setter ───────────────────────────────────
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    // ─── Borrow History Methods ───────────────────
    public void addBorrowRecord(BorrowRecord record) {
        borrowHistory.add(record);
    }

    // ─── Override displayInfo ─────────────────────
    @Override
    public void displayInfo() {
        System.out.println("============================");
        System.out.println("         MEMBER INFO        ");
        System.out.println("============================");
        System.out.println("Member ID : " + memberId);
        System.out.println("Name      : " + getName());
        System.out.println("Email     : " + getEmail());
        System.out.println("Books     : " + borrowHistory.size() + " borrowed");
        System.out.println("============================");
    }
}