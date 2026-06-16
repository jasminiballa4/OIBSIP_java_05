// Class 4 — Admin has full control: add/update/delete books and members, issue, return

import java.util.Scanner;

public class AdminModule {

    private Library library;
    private Scanner sc;

    public AdminModule(Library library, Scanner sc) {
        this.library = library;
        this.sc      = sc;
    }

    public void showMenu() {
        while (true) {
            System.out.println();
            System.out.println("╔══════════════════════════════════════════╗");
            System.out.println("║           ADMIN CONTROL PANEL           ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  1. View All Books                      ║");
            System.out.println("║  2. Add a Book                          ║");
            System.out.println("║  3. Update a Book                       ║");
            System.out.println("║  4. Delete a Book                       ║");
            System.out.println("║  5. Issue Book to Member                ║");
            System.out.println("║  6. Return Book from Member             ║");
            System.out.println("║  7. View All Members                    ║");
            System.out.println("║  8. Add a Member                        ║");
            System.out.println("║  9. Delete a Member                     ║");
            System.out.println("║  0. Logout                              ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("  Choose option: ");

            String choice = sc.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1" -> viewAllBooks();
                case "2" -> addBook();
                case "3" -> updateBook();
                case "4" -> deleteBook();
                case "5" -> issueBook();
                case "6" -> returnBook();
                case "7" -> viewAllMembers();
                case "8" -> addMember();
                case "9" -> deleteMember();
                case "0" -> { System.out.println("  Admin logged out.\n"); return; }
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

    // ── Add Book ───────────────────────────────
    private void addBook() {
        System.out.println("========== ADD BOOK ==========");
        System.out.print("  Book ID   : ");
        String id = sc.nextLine().trim().toUpperCase();
        if (library.bookIdExists(id)) {
            System.out.println("  Book ID already exists.\n"); return;
        }
        System.out.print("  Title     : ");
        String title = sc.nextLine().trim();
        System.out.print("  Author    : ");
        String author = sc.nextLine().trim();
        System.out.print("  Category  : ");
        String category = sc.nextLine().trim();

        library.addBook(new Book(id, title, author, category));
        System.out.println("  Book added successfully!\n");
    }

    // ── Update Book ────────────────────────────
    private void updateBook() {
        System.out.println("========== UPDATE BOOK ==========");
        System.out.print("  Enter Book ID to update: ");
        String id = sc.nextLine().trim().toUpperCase();
        Book b = library.findBook(id);
        if (b == null) { System.out.println("  Book not found.\n"); return; }

        System.out.println("  Current Title    : " + b.getTitle());
        System.out.print("  New Title (Enter to keep): ");
        String title = sc.nextLine().trim();
        if (!title.isEmpty()) b.setTitle(title);

        System.out.println("  Current Author   : " + b.getAuthor());
        System.out.print("  New Author (Enter to keep): ");
        String author = sc.nextLine().trim();
        if (!author.isEmpty()) b.setAuthor(author);

        System.out.println("  Current Category : " + b.getCategory());
        System.out.print("  New Category (Enter to keep): ");
        String category = sc.nextLine().trim();
        if (!category.isEmpty()) b.setCategory(category);

        System.out.println("  Book updated successfully!\n");
    }

    // ── Delete Book ────────────────────────────
    private void deleteBook() {
        System.out.println("========== DELETE BOOK ==========");
        System.out.print("  Enter Book ID to delete: ");
        String id = sc.nextLine().trim().toUpperCase();
        Book b = library.findBook(id);
        if (b == null) { System.out.println("  Book not found.\n"); return; }
        if (b.isIssued()) { System.out.println("  Cannot delete — book is currently issued.\n"); return; }

        System.out.print("  Are you sure? (yes / no): ");
        if (sc.nextLine().trim().equalsIgnoreCase("yes")) {
            library.removeBook(id);
            System.out.println("  Book deleted.\n");
        } else {
            System.out.println("  Cancelled.\n");
        }
    }

    // ── Issue Book ─────────────────────────────
    private void issueBook() {
        System.out.println("========== ISSUE BOOK ==========");
        System.out.print("  Enter Book ID   : ");
        String bookId = sc.nextLine().trim().toUpperCase();
        Book b = library.findBook(bookId);
        if (b == null)      { System.out.println("  Book not found.\n"); return; }
        if (b.isIssued())   { System.out.println("  Book is already issued to " + b.getIssuedTo() + ".\n"); return; }

        System.out.print("  Enter Member ID : ");
        String memberId = sc.nextLine().trim().toUpperCase();
        if (!library.memberIdExists(memberId)) { System.out.println("  Member not found.\n"); return; }

        b.issue(memberId);
        System.out.println("  Book \"" + b.getTitle() + "\" issued to " + memberId + " successfully!\n");
    }

    // ── Return Book ────────────────────────────
    private void returnBook() {
        System.out.println("========== RETURN BOOK ==========");
        System.out.print("  Enter Book ID: ");
        String bookId = sc.nextLine().trim().toUpperCase();
        Book b = library.findBook(bookId);
        if (b == null)     { System.out.println("  Book not found.\n"); return; }
        if (!b.isIssued()) { System.out.println("  This book was not issued.\n"); return; }

        System.out.println("  Book \"" + b.getTitle() + "\" was issued to: " + b.getIssuedTo());
        b.returnBook();
        System.out.println("  Book returned successfully!\n");
    }

    // ── View All Members ───────────────────────
    private void viewAllMembers() {
        System.out.println("========== ALL MEMBERS ==========");
        System.out.printf("  %-10s %-20s %-25s%n", "Member ID", "Name", "Email");
        System.out.println("  " + "-".repeat(58));
        for (Member m : library.getAllMembers()) m.printDetails();
        System.out.println();
    }

    // ── Add Member ─────────────────────────────
    private void addMember() {
        System.out.println("========== ADD MEMBER ==========");
        System.out.print("  Member ID : ");
        String id = sc.nextLine().trim().toUpperCase();
        if (library.memberIdExists(id)) { System.out.println("  Member ID already exists.\n"); return; }
        System.out.print("  Name      : ");
        String name = sc.nextLine().trim();
        System.out.print("  Email     : ");
        String email = sc.nextLine().trim();
        System.out.print("  Password  : ");
        String password = sc.nextLine().trim();

        library.addMember(new Member(id, name, email, password));
        System.out.println("  Member added successfully!\n");
    }

    // ── Delete Member ──────────────────────────
    private void deleteMember() {
        System.out.println("========== DELETE MEMBER ==========");
        System.out.print("  Enter Member ID to delete: ");
        String id = sc.nextLine().trim().toUpperCase();
        if (!library.memberIdExists(id)) { System.out.println("  Member not found.\n"); return; }

        System.out.print("  Are you sure? (yes / no): ");
        if (sc.nextLine().trim().equalsIgnoreCase("yes")) {
            library.removeMember(id);
            System.out.println("  Member deleted.\n");
        } else {
            System.out.println("  Cancelled.\n");
        }
    }
}
