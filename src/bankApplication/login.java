package bankApplication;

import java.util.Scanner;

public class login {
    public static void page(Scanner input) {
        String choice;

        do {
            System.out.println("--- My Account ---");
            System.out.println("[1.] Logout");
            System.out.print("Enter your choice: ");
            choice = input.nextLine().trim();
        } while (!choice.equals("1"));
    }
}