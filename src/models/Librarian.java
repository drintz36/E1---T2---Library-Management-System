package models;

public class Librarian extends Person {

    // ─── Fields ───────────────────────────────────
    private String staffId;

    // ─── Constructor ──────────────────────────────
    public Librarian(String id, String name, String email, String password, String staffId) {
        super(id, name, email, password);
        this.staffId = staffId;
    }

    // ─── Getter & Setter ──────────────────────────
    public String getStaffId()            { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }

    // ─── Override displayInfo ─────────────────────
    @Override
    public void displayInfo() {
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │         LIBRARIAN INFORMATION       │");
        System.out.println("  ├─────────────────────────────────────┤");
        System.out.printf( "  │  Staff ID : %-24s │%n", staffId);
        System.out.printf( "  │  Name     : %-24s │%n", getName());
        System.out.printf( "  │  Email    : %-24s │%n", getEmail());
        System.out.println("  └─────────────────────────────────────┘");
    }
}