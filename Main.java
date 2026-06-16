// Class 6 — Entry point, handles login and routes to Admin or User module

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc      = new Scanner(System.in);
        Library library = new Library();

        printBanner();

        while (true) {
            System.out.println("  Who are you logging in as?");
            System.out.println("  1. Admin");
            System.out.println("  2. User / Member");
            System.out.println("  3. Exit");
            System.out.print("  Choose (1/2/3): ");
            String type = sc.nextLine().trim();
            System.out.println();

            if (type.equals("1")) {
                adminLogin(library, sc);
            } else if (type.equals("2")) {
                userLogin(library, sc);
            } else if (type.equals("3")) {
                System.out.println("  Thank you for visiting the Digital Library. Goodbye!");
                break;
            } else {
                System.out.println("  Invalid choice.\n");
            }
        }

        sc.close();
    }

    // ── Admin Login ────────────────────────────
    static void adminLogin(Library library, Scanner sc) {
        System.out.println("========== ADMIN LOGIN ==========");
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("  Admin ID       : ");
            String id = sc.nextLine().trim();
            System.out.print("  Admin Password : ");
            String pass = sc.nextLine().trim();

            if (id.equals("admin") && pass.equals("admin123")) {
                System.out.println("\n  Admin login successful! Welcome.\n");
                AdminModule admin = new AdminModule(library, sc);
                admin.showMenu();
                return;
            } else {
                attempts++;
                System.out.println("  Wrong credentials. " + (3 - attempts) + " attempt(s) left.\n");
            }
        }
        System.out.println("  Too many failed attempts.\n");
    }

    // ── User Login ─────────────────────────────
    static void userLogin(Library library, Scanner sc) {
        System.out.println("========== MEMBER LOGIN ==========");
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("  Member ID : ");
            String id = sc.nextLine().trim().toUpperCase();
            System.out.print("  Password  : ");
            String pass = sc.nextLine().trim();

            Member member = library.findMemberByCredentials(id, pass);
            if (member != null) {
                System.out.println("\n  Login successful! Welcome, " + member.getName() + ".\n");
                UserModule user = new UserModule(library, member, sc);
                user.showMenu();
                return;
            } else {
                attempts++;
                System.out.println("  Wrong credentials. " + (3 - attempts) + " attempt(s) left.\n");
            }
        }
        System.out.println("  Too many failed attempts.\n");
    }

    static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║        DIGITAL LIBRARY MANAGEMENT           ║");
        System.out.println("║       OIBSIP Java Internship - Task 5       ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  Admin   → ID: admin     | Password: admin123");
        System.out.println("  Member  → ID: M001      | Password: pass123");
        System.out.println("  Member  → ID: M002      | Password: pass456");
        System.out.println();
    }
}
