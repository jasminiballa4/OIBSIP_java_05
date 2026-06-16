// Class 3 — Central data store for all books and members

import java.util.ArrayList;

public class Library {

    private ArrayList<Book>   books   = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public Library() {
        // Pre-loaded books
        books.add(new Book("B001", "Java Programming",         "James Gosling",    "Technology"));
        books.add(new Book("B002", "Data Structures",          "Mark Allen Weiss", "Technology"));
        books.add(new Book("B003", "Clean Code",               "Robert C. Martin", "Technology"));
        books.add(new Book("B004", "The Great Gatsby",         "F. Scott Fitzgerald", "Fiction"));
        books.add(new Book("B005", "To Kill a Mockingbird",    "Harper Lee",       "Fiction"));
        books.add(new Book("B006", "A Brief History of Time",  "Stephen Hawking",  "Science"));
        books.add(new Book("B007", "Atomic Habits",            "James Clear",      "Self Help"));
        books.add(new Book("B008", "The Alchemist",            "Paulo Coelho",     "Fiction"));

        // Pre-loaded members
        members.add(new Member("M001", "Jasmini Balla", "jasmini@email.com", "pass123"));
        members.add(new Member("M002", "Ravi Kumar",    "ravi@email.com",    "pass456"));
    }

    // ── Book operations ────────────────────────
    public ArrayList<Book> getAllBooks()    { return books; }

    public Book findBook(String bookId) {
        for (Book b : books)
            if (b.getBookId().equalsIgnoreCase(bookId)) return b;
        return null;
    }

    public boolean bookIdExists(String bookId) {
        return findBook(bookId) != null;
    }

    public void addBook(Book b)    { books.add(b); }

    public boolean removeBook(String bookId) {
        Book b = findBook(bookId);
        if (b != null && !b.isIssued()) { books.remove(b); return true; }
        return false;
    }

    // ── Member operations ──────────────────────
    public ArrayList<Member> getAllMembers() { return members; }

    public Member findMember(String memberId) {
        for (Member m : members)
            if (m.getMemberId().equalsIgnoreCase(memberId)) return m;
        return null;
    }

    public Member findMemberByCredentials(String memberId, String password) {
        Member m = findMember(memberId);
        if (m != null && m.validatePassword(password)) return m;
        return null;
    }

    public boolean memberIdExists(String memberId) {
        return findMember(memberId) != null;
    }

    public void addMember(Member m)    { members.add(m); }

    public boolean removeMember(String memberId) {
        Member m = findMember(memberId);
        if (m != null) { members.remove(m); return true; }
        return false;
    }
}
