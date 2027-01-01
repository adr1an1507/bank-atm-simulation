package bankApplication;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String choice;

        do {
            showMenu();
            choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    Screen.clear();
                    login.page(input);
                    Screen.clear();
                    break;
                case "2":
                    Screen.clear();
                    register.page(input);
                    Screen.clear();
                    break;
                case "3":
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (!choice.equals("3"));

        input.close();
    }

    // This method prints the main menu and input prompt
    private static void showMenu() {
        System.out.println("\nBayan Secure Bank");
        System.out.println("[1.] Login");
        System.out.println("[2.] Register");
        System.out.println("[3.] Exit");
        System.out.print("Enter your choice: ");
    }
}

