public class PalindromeCheckerApp {

    public static final String APP_NAME    = "Palindrome Checker";
    public static final String APP_VERSION = "1.0.0";


    public static void main(String[] args) {
        displayWelcome();
        System.out.println("\nProceeding to the next use case...");

    }

    private static void displayWelcome() {
        System.out.println("======================================");
        System.out.println("       Welcome to " + APP_NAME);
        System.out.println("       Version: " + APP_VERSION);
        System.out.println("======================================");
    }
}