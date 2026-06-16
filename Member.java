// Class 2 — Stores member details

public class Member {

    private String memberId;
    private String name;
    private String email;
    private String password;

    public Member(String memberId, String name, String email, String password) {
        this.memberId = memberId;
        this.name     = name;
        this.email    = email;
        this.password = password;
    }

    public String getMemberId() { return memberId; }
    public String getName()     { return name; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }

    public void setName(String name)       { this.name  = name; }
    public void setEmail(String email)     { this.email = email; }

    public boolean validatePassword(String entered) {
        return this.password.equals(entered);
    }

    public void printDetails() {
        System.out.printf("  %-10s %-20s %-25s%n", memberId, name, email);
    }
}
