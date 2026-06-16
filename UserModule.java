// Class 5 — User has limited access: view, search, browse by category, issue, return, email query

import java.util.Scanner;

public class UserModule {

    private Library library;
    private Member  member;
    private Scanner sc;

    public UserModule(Library library, Member member, Scanner sc) {
        this.library = library;
        this.member  = member;
        this.sc      = sc;
    }

    public void showMenu() {
        while (true) {
            System.out.println();
            System.out.println("╔══════════════════════════════════════════╗");
            System.out.println("║             USER PORTAL                 ║");
            System.out.println("║  Welcome, " + padRight(member.getName(), 30) + "║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  1. View All Books                      ║");
            System.out.println("║  2. Search Book by Title                ║");
            System.out.println("║  3. Browse by Category                  ║");
            System.out.println("║  4. Issue a Book                        ║");
            System.out.println("║  5. Return a Book                       ║");
            System.out.println("║  6. Send Email Query                    ║");
            System.out.println("║  0. Logout                              ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("  Choose option: ");

            String choice = sc.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1" -> viewAllBooks();
                case "2" -> searchBook();
                case "3" -> browseByCategory();
                case "4" -> issueBook();
                case "5" -> returnBook();
                case "6" -> sendEmailQuery();
                case "0" -> { System.out.println("  Logged out. Goodbye, " + member.getName() + "!\n"); return; }
                default  -> System.out.println("  Invalid option.\n");
            }
        }
    }

    // ── View All Books ─────────────────────────
    private void viewAllBooks() {
        System.out.println("========== ALL BOOKS ==========");
        System.out.printf("  %-8s %-30s %-20s %-15s %-10s%n",
            "ID", "Title", "Author", "Category", "Status");
        System.out.println("  " + "-".repeat(88));
        for (Book b : library.getAllBooks()) b.printDetails();
        System.out.println();
    }

    // ── Search Book ────────────────────────────
    private void searchBook() {
        System.out.println("========== SEARCH BOOK ==========");
        System.out.print("  Enter title keyword: ");
        String keyword = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        System.out.printf("  %-8s %-30s %-20s %-15s %-10s%n",
            "ID", "Title", "Author", "Category", "Status");
        System.out.println("  " + "-".repeat(88));
        for (Book b : library.getAllBooks()) {
            if (b.getTitle().toLowerCase().contains(keyword)) {
                b.printDetails();
                found = true;
            }
        }
        if (!found) System.out.println("  No books found matching \"" + keyword + "\".");
        System.out.println();
    }

    // ── Browse by Category ─────────────────────
    private void browseByCategory() {
        System.out.println("========== BROWSE BY CATEGORY ==========");
        System.out.println("  Categories: Technology | Fiction | Science | Self Help");
        System.out.print("  Enter category: ");
        String category = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        System.out.printf("  %-8s %-30s %-20s %-15s %-10s%n",
            "ID", "Title", "Author", "Category", "Status");
        System.out.println("  " + "-".repeat(88));
        for (Book b : library.getAllBooks()) {
            if (b.getCategory().toLowerCase().contains(category)) {
                b.printDetails();
                found = true;
            }
        }
        if (!found) System.out.println("  No books found in category \"" + category + "\".");
        System.out.println();
    }

    // ── Issue Book ─────────────────────────────
    private void issueBook() {
        System.out.println("========== ISSUE BOOK ==========");
        System.out.print("  Enter Book ID to issue: ");
        String bookId = sc.nextLine().trim().toUpperCase();
        Book b = library.findBook(bookId);

        if (b == null)    { System.out.println("  Book not found.\n"); return; }
        if (b.isIssued()) { System.out.println("  Sorry, this book is already issued.\n"); return; }

        b.issue(member.getMemberId());
        System.out.println("  Book \"" + b.getTitle() + "\" issued to you successfully!");
        System.out.println("  Please return it on time.\n");
    }

    // ── Return Book ────────────────────────────
    private void returnBook() {
        System.out.println("========== RETURN BOOK ==========");
        System.out.print("  Enter Book ID to return: ");
        String bookId = sc.nextLine().trim().toUpperCase();
        Book b = library.findBook(bookId);

        if (b == null)     { System.out.println("  Book not found.\n"); return; }
        if (!b.isIssued()) { System.out.println("  This book was not issued.\n"); return; }
        if (!b.getIssuedTo().equals(member.getMemberId())) {
            System.out.println("  This book was not issued to your account.\n"); return;
        }

        b.returnBook();
        System.out.println("  Book \"" + b.getTitle() + "\" returned successfully. Thank you!\n");
    }

    // ── Send Email Query ───────────────────────
    private void sendEmailQuery() {
        System.out.println("========== SEND EMAIL QUERY ==========");
        System.out.println("  Your email : " + member.getEmail());
        System.out.print("  Subject    : ");
        String subject = sc.nextLine().trim();
        System.out.print("  Message    : ");
        String message = sc.nextLine().trim();

        if (subject.isEmpty() || message.isEmpty()) {
            System.out.println("  Subject and message cannot be empty.\n"); return;
        }

        System.out.println();
        System.out.println("  ✔ Your query has been submitted!");
        System.out.println("  From    : " + member.getEmail());
        System.out.println("  Subject : " + subject);
        System.out.println("  Message : " + message);
        System.out.println("  The library team will get back to you soon.\n");
    }

    private String padRight(String s, int n) {
        return String.format("%-" + n + "s", s.length() > n ? s.substring(0, n) : s);
    }
}
