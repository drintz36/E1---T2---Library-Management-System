package services;

import models.BorrowRecord;
import models.Librarian;

import java.util.ArrayList;
import java.util.List;

public class LibrarianService {

    // ─── Fields ───────────────────────────────────
    private List<Librarian> librarians;

    // ─── Constructor ──────────────────────────────
    public LibrarianService() {
        this.librarians = new ArrayList<>();
    }

    // ─── Register Librarian ───────────────────────
    public void register(String name, String email, String password) {
        // Check if email already exists
        for (Librarian librarian : librarians) {
            if (librarian.getEmail().equals(email)) {
                System.out.println("Email already registered!");
                return;
            }
        }
        String id = "L" + (librarians.size() + 1);
        String staffId = "STAFF" + (librarians.size() + 1);
        Librarian librarian = new Librarian(id, name, email, password, staffId);
        librarians.add(librarian);
        System.out.println("Librarian registered successfully!");
        System.out.println("Your Staff ID : " + staffId);
    }

    // ─── Login Librarian ──────────────────────────
    public Librarian login(String email, String password) {
        for (Librarian librarian : librarians) {
            if (librarian.getEmail().equals(email) &&
                    librarian.getPassword().equals(password)) {
                System.out.println("Login successful! Welcome " + librarian.getName());
                return librarian;
            }
        }
        System.out.println("Invalid email or password!");
        return null;
    }

    // ─── View All Librarians ──────────────────────
    public void viewAllLibrarians() {
        if (librarians.isEmpty()) {
            System.out.println("No librarians registered!");
        } else {
            System.out.println("============================");
            System.out.println("      ALL LIBRARIANS        ");
            System.out.println("============================");
            for (Librarian librarian : librarians) {
                librarian.displayInfo();
            }
        }
    }

    // ─── Get All Librarians ───────────────────────
    public List<Librarian> getAllLibrarians() {
        return librarians;
    }
}