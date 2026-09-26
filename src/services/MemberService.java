package services;

import models.Book;
import models.BorrowRecord;
import models.Member;

import java.util.ArrayList;
import java.util.List;

public class MemberService {

    // ─── Fields ───────────────────────────────────
    private List<Member> members;
    private List<BorrowRecord> allBorrowRecords;

    // ─── Constructor ──────────────────────────────
    public MemberService() {
        this.members = new ArrayList<>();
        this.allBorrowRecords = new ArrayList<>();
    }

    // ─── Register ─────────────────────────────────
    public void register(String name, String email, String password) {
        for (Member m : members) {
            if (m.getEmail().equals(email)) {
                System.out.println("  ❌ Email already registered!");
                return;
            }
        }
        String id       = "U" + (members.size() + 1);
        String memberId = "MEM" + (members.size() + 1);
        members.add(new Member(id, name, email, password, memberId));
        System.out.println("  ✅ Member registered successfully!");
        System.out.println("  Your Member ID : " + memberId);
    }

    // ─── Login ────────────────────────────────────
    public Member login(String email, String password) {
        for (Member m : members) {
            if (m.getEmail().equals(email) && m.getPassword().equals(password)) {
                System.out.println("  ✅ Login successful! Welcome " + m.getName());
                return m;
            }
        }
        System.out.println("  ❌ Invalid email or password!");
        return null;
    }

    // ─── Borrow Book ──────────────────────────────
    public void borrowBook(Member member, Book book) {
        if (!book.isAvailable()) {
            System.out.println("  ❌ Sorry! This book is not available!");
            return;
        }
        for (BorrowRecord r : member.getBorrowHistory()) {
            if (r.getBookId().equals(book.getBookId()) && !r.isReturned()) {
                System.out.println("  ❌ You already borrowed this book!");
                return;
            }
        }
        String recordId = "REC" + (allBorrowRecords.size() + 1);
        BorrowRecord record = new BorrowRecord(recordId, member.getMemberId(), book.getBookId(), book.getTitle());
        book.setQuantity(book.getQuantity() - 1);
        member.addBorrowRecord(record);
        allBorrowRecords.add(record);
        System.out.println("  ✅ Book borrowed successfully!");
        System.out.println("  Record ID : " + recordId);
        System.out.println("  Book      : " + book.getTitle());
        System.out.println("  Date      : " + record.getBorrowDate());
    }

    // ─── Return Book ──────────────────────────────
    public void returnBook(Member member, Book book) {
        for (BorrowRecord r : member.getBorrowHistory()) {
            if (r.getBookId().equals(book.getBookId()) && !r.isReturned()) {
                r.markAsReturned();
                book.setQuantity(book.getQuantity() + 1);
                System.out.println("  ✅ Book returned successfully!");
                System.out.println("  Book : " + book.getTitle());
                System.out.println("  Date : " + r.getReturnDate());
                return;
            }
        }
        System.out.println("  ❌ No borrow record found for this book!");
    }

    // ─── View My History ──────────────────────────
    public void viewMyHistory(Member member) {
        System.out.println();
        if (member.getBorrowHistory().isEmpty()) {
            System.out.println("  ❌ No borrow history found!");
        } else {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║           MY BORROW HISTORY          ║");
            System.out.println("╚══════════════════════════════════════╝");
            for (BorrowRecord r : member.getBorrowHistory()) {
                r.displayRecord();
            }
        }
    }

    // ─── View All Borrow Records ──────────────────
    public void viewAllBorrowRecords() {
        System.out.println();
        if (allBorrowRecords.isEmpty()) {
            System.out.println("  ❌ No borrow records found!");
        } else {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║          ALL BORROW RECORDS          ║");
            System.out.println("╚══════════════════════════════════════╝");
            for (BorrowRecord r : allBorrowRecords) {
                r.displayRecord();
            }
        }
    }

    // ─── Getters & Setters ────────────────────────
    public List<Member> getAllMembers()             { return members; }
    public void setMembers(List<Member> members)   { this.members = members; }
    public List<BorrowRecord> getAllBorrowRecords() { return allBorrowRecords; }
    public void setAllBorrowRecords(List<BorrowRecord> records) { this.allBorrowRecords = records; }

    public Member findMemberById(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) return m;
        }
        return null;
    }
}