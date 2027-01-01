package bankApplication;

// Utility class for terminal display actions.
public class Screen {

    /**
     * Clears the terminal screen.
     * May not work in buil-in IDE consoles.
     */
    public static void clear() {
        try {
            // Clearing works differently operating system  
            if (System.getProperty("os.name").startsWith("Windows")) {
                // cls is a cmd command, so run it through cmd.
                //inheritID() applies it to this terminal; waitFor() lets it finish first.
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // ANSI codes: \033[H moves the cursor home, \033[2J clears the screen
                System.out.print("\033[H\033[2J");
                System.out.flush(); // send immeadiately
            }
        } catch (Exception e) {
            // A failed clear shouldn't crash the app. 
            System.out.println("Could not clear the screen.");
        }
    }
}