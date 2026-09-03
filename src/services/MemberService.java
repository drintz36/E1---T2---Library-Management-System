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

    // ─── Register Member ──────────────────────────
    public void register(String name, String email, String password) {
        // Check if email already exists
        for (Member member : members) {
            if (member.getEmail().equals(email)) {
                System.out.println("❌ Email already registered!");
                return;
            }
        }
        String id = "U" + (members.size() + 1);
        String memberId = "MEM" + (members.size() + 1);
        Member member = new Member(id, name, email, password, memberId);
        members.add(member);
        System.out.println("✅ Member registered successfully!");
        System.out.println("Your Member ID : " + memberId);
    }

    // ─── Login Member ─────────────────────────────
    public Member login(String email, String password) {
        for (Member member : members) {
            if (member.getEmail().equals(email) &&
                    member.getPassword().equals(password)) {
                System.out.println("✅ Login successful! Welcome " + member.getName());
                return member;
            }
        }
        System.out.println("❌ Invalid email or password!");
        return null;
    }

    // ─── Borrow Book ──────────────────────────────
    public void borrowBook(Member member, Book book) {
        // Check if book is available
        if (!book.isAvailable()) {
            System.out.println("❌ Sorry! This book is not available!");
            return;
        }
        // Check if member already borrowed this book
        for (BorrowRecord record : member.getBorrowHistory()) {
            if (record.getBookId().equals(book.getBookId()) && !record.isReturned()) {
                System.out.println("❌ You already borrowed this book!");
                return;
            }
        }
        // Create borrow record
        String recordId = "REC" + (allBorrowRecords.size() + 1);
        BorrowRecord record = new BorrowRecord(recordId, member.getMemberId(), book.getBookId(), book.getTitle());

        // Update book quantity
        book.setQuantity(book.getQuantity() - 1);

        // Add record to member and global list
        member.addBorrowRecord(record);
        allBorrowRecords.add(record);

        System.out.println("✅ Book borrowed successfully!");
        System.out.println("Record ID : " + recordId);
        System.out.println("Book      : " + book.getTitle());
        System.out.println("Date      : " + record.getBorrowDate());
    }

    // ─── Return Book ──────────────────────────────
    public void returnBook(Member member, Book book) {
        // Find the borrow record
        for (BorrowRecord record : member.getBorrowHistory()) {
            if (record.getBookId().equals(book.getBookId()) && !record.isReturned()) {
                // Mark as returned
                record.markAsReturned();
                // Update book quantity
                book.setQuantity(book.getQuantity() + 1);
                System.out.println("✅ Book returned successfully!");
                System.out.println("Book  : " + book.getTitle());
                System.out.println("Date  : " + record.getReturnDate());
                return;
            }
        }
        System.out.println("❌ No borrow record found for this book!");
    }

    // ─── View My Borrow History ───────────────────
    public void viewMyHistory(Member member) {
        if (member.getBorrowHistory().isEmpty()) {
            System.out.println("❌ No borrow history found!");
        } else {
            System.out.println("============================");
            System.out.println("      MY BORROW HISTORY     ");
            System.out.println("============================");
            for (BorrowRecord record : member.getBorrowHistory()) {
                record.displayRecord();
            }
        }
    }

    // ─── View All Members ─────────────────────────
    public void viewAllMembers() {
        if (members.isEmpty()) {
            System.out.println("❌ No members registered!");
        } else {
            System.out.println("============================");
            System.out.println("        ALL MEMBERS         ");
            System.out.println("============================");
            for (Member member : members) {
                member.displayInfo();
            }
        }
    }

    // ─── View All Borrow Records ──────────────────
    public void viewAllBorrowRecords() {
        if (allBorrowRecords.isEmpty()) {
            System.out.println("❌ No borrow records found!");
        } else {
            System.out.println("============================");
            System.out.println("     ALL BORROW RECORDS     ");
            System.out.println("============================");
            for (BorrowRecord record : allBorrowRecords) {
                record.displayRecord();
            }
        }
    }

    // ─── Get All Members ──────────────────────────
    public List<Member> getAllMembers() {
        return members;
    }

    // ─── Find Member by ID ────────────────────────
    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }
}