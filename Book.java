// Class 1 — Stores book details

public class Book {

    private String bookId;
    private String title;
    private String author;
    private String category;
    private boolean isIssued;
    private String issuedTo; // member ID who has it

    public Book(String bookId, String title, String author, String category) {
        this.bookId   = bookId;
        this.title    = title;
        this.author   = author;
        this.category = category;
        this.isIssued = false;
        this.issuedTo = null;
    }

    public String  getBookId()   { return bookId; }
    public String  getTitle()    { return title; }
    public String  getAuthor()   { return author; }
    public String  getCategory() { return category; }
    public boolean isIssued()    { return isIssued; }
    public String  getIssuedTo() { return issuedTo; }

    public void setTitle(String title)       { this.title    = title; }
    public void setAuthor(String author)     { this.author   = author; }
    public void setCategory(String category) { this.category = category; }

    public void issue(String memberId) {
        this.isIssued = true;
        this.issuedTo = memberId;
    }

    public void returnBook() {
        this.isIssued = false;
        this.issuedTo = null;
    }

    public void printDetails() {
        System.out.printf("  %-8s %-30s %-20s %-15s %-10s%n",
            bookId, title, author, category,
            isIssued ? "Issued (" + issuedTo + ")" : "Available");
    }
}
