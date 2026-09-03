package models;

public class Librarian extends Person {

    // ─── Fields ───────────────────────────────────
    private String staffId;

    // ─── Constructor ──────────────────────────────
    public Librarian(String id, String name, String email, String password, String staffId) {
        super(id, name, email, password);
        this.staffId = staffId;
    }

    // ─── Getter ───────────────────────────────────
    public String getStaffId() {
        return staffId;
    }

    // ─── Setter ───────────────────────────────────
    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    // ─── Override displayInfo ─────────────────────
    @Override
    public void displayInfo() {
        System.out.println("============================");
        System.out.println("        LIBRARIAN INFO      ");
        System.out.println("============================");
        System.out.println("Staff ID  : " + staffId);
        System.out.println("Name      : " + getName());
        System.out.println("Email     : " + getEmail());
        System.out.println("============================");
    }
}