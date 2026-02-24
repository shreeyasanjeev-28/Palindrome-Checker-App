public class PalindromeCheckerApp {


    private static final String INPUT_STRING = "madam";

    public static void main(String[] args) {
        System.out.println("=== UC2: Hardcoded Palindrome Check ===\n");

        System.out.println("Input String: \"" + INPUT_STRING + "\"");

        boolean isPalindrome = checkPalindrome(INPUT_STRING);
        printResult(INPUT_STRING, isPalindrome);

        System.out.println("\nProgram exiting...");
    }

    private static boolean checkPalindrome(String str) {
        String normalized = str.toLowerCase();

        String reversed = new StringBuilder(normalized).reverse().toString();

        if (normalized.equals(reversed)) {
            return true;
        } else {
            return false;
        }
    }

    private static void printResult(String str, boolean result) {
        System.out.print("Result: \"" + str + "\" is ");

        if (result) {
            System.out.println("a PALINDROME.");
        } else {
            System.out.println("NOT a palindrome.");
        }
    }
}
