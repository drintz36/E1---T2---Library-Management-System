package models;

public class EBook extends Book {

    // ─── Fields ───────────────────────────────────
    private String fileFormat;
    private String downloadLink;

    // ─── Constructor ──────────────────────────────
    public EBook(String bookId, String title, String author, String genre, int yearPublished, int quantity, String fileFormat, String downloadLink) {
        super(bookId, title, author, genre, yearPublished, quantity);
        this.fileFormat = fileFormat;
        this.downloadLink = downloadLink;
    }

    // ─── Getters ──────────────────────────────────
    public String getFileFormat() {
        return fileFormat;
    }

    public String getDownloadLink() {
        return downloadLink;
    }

    // ─── Setters ──────────────────────────────────
    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }

    public void setDownloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }

    // ─── Override displayInfo ─────────────────────
    @Override
    public void displayInfo() {
        System.out.println("============================");
        System.out.println("        EBOOK INFO          ");
        System.out.println("============================");
        System.out.println("Book ID     : " + getBookId());
        System.out.println("Title       : " + getTitle());
        System.out.println("Author      : " + getAuthor());
        System.out.println("Genre       : " + getGenre());
        System.out.println("Year        : " + getYearPublished());
        System.out.println("Quantity    : " + getQuantity());
        System.out.println("Status      : " + (isAvailable() ? "Available ✅" : "Not Available ❌"));
        System.out.println("File Format : " + fileFormat);
        System.out.println("Download    : " + downloadLink);
        System.out.println("============================");
    }
}