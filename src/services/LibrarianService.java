package services;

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

    // ─── Register ─────────────────────────────────
    public void register(String name, String email, String password) {
        for (Librarian l : librarians) {
            if (l.getEmail().equals(email)) {
                System.out.println("  ❌ Email already registered!");
                return;
            }
        }
        String id      = "L" + (librarians.size() + 1);
        String staffId = "STAFF" + (librarians.size() + 1);
        librarians.add(new Librarian(id, name, email, password, staffId));
        System.out.println("  ✅ Librarian registered successfully!");
        System.out.println("  Your Staff ID : " + staffId);
    }

    // ─── Login ────────────────────────────────────
    public Librarian login(String email, String password) {
        for (Librarian l : librarians) {
            if (l.getEmail().equals(email) && l.getPassword().equals(password)) {
                System.out.println("  ✅ Login successful! Welcome " + l.getName());
                return l;
            }
        }
        System.out.println("  ❌ Invalid email or password!");
        return null;
    }

    // ─── Getters & Setters ────────────────────────
    public List<Librarian> getAllLibrarians()          { return librarians; }
    public void setLibrarians(List<Librarian> librarians) { this.librarians = librarians; }
}