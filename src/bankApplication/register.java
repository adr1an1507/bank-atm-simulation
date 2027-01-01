package bankApplication;

import java.util.Scanner;

/** Registration screen. */
public class register {
    private static final String NAME = "\\p{L}[\\p{L} .'-]*";
    private static final String OPTIONAL_NAME = "(" + NAME + ")?";
    private static final String PHONE = "09\\d{9}";
    private static final String EMAIL = "[^@\\s]+@[^@\\s]+\\.[^@\\s]+";
    private static final String PASSWORD = "(?=.*[A-Za-z])(?=.*\\d)\\S{8,}";

    public static void page(Scanner input) {
        String choice;

        do {
            showMenu();
            choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    createAccount(input);
                    return;
                case "2":
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (true);
    }

    private static void showMenu() {
        System.out.println("--- Register ---");
        System.out.println("[1.] Create new account");
        System.out.println("[2.] Back to main menu");
        System.out.print("Enter your choice: ");
    }

    /** Collects account details. Entering 0 cancels at any field. */
    private static void createAccount(Scanner input) {
        Screen.clear();
        System.out.println("--- Create Account (0 to cancel) ---");

        String firstName = readField(input, "First name: ", NAME, "Enter a valid name.");
        if (firstName == null) return;

        String lastName = readField(input, "Last name: ", NAME, "Enter a valid name.");
        if (lastName == null) return;

        String middleName = readField(input, "Middle name (Enter to skip): ",
                OPTIONAL_NAME, "Enter a valid name.");
        if (middleName == null) return;

        String phone = readField(input, "Phone number: ", PHONE,
                "Use 11 digits starting with 09.");
        if (phone == null) return;

        String email = readField(input, "Email: ", EMAIL, "Enter a valid email.");
        if (email == null) return;

        String password = readPassword(input);
        if (password == null) return;

        // TODO: save the account
        System.out.println("\nThanks, " + firstName + "! Your details are valid.");
        System.out.print("Press Enter to continue...");
        input.nextLine();
    }

    /** Asks until the password is valid and confirmed; null if cancelled. */
    private static String readPassword(Scanner input) {
        while (true) {
            String password = readField(input, "Password: ", PASSWORD,
                    "Use 8+ characters with a letter and a number, no spaces.");
            if (password == null) return null;

            System.out.print("Confirm password: ");
            String confirm = input.nextLine().trim();

            if (confirm.equals("0")) return null;
            if (confirm.equals(password)) return password;

            System.out.println("Passwords do not match.");
        }
    }

    /** Asks until the input matches the pattern; null if cancelled. */
    private static String readField(Scanner input, String prompt,
                                    String pattern, String error) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();

            if (value.equals("0")) return null;
            if (value.matches(pattern)) return value;

            System.out.println(error);
        }
    }
}