public class PalindromeCheckerApp {

    private static final String INPUT_STRING = "madam";

    public static void main(String[] args) {
        System.out.println("=== UC3: Palindrome Check Using String Reverse ===\n");

        System.out.println("Input String: \"" + INPUT_STRING + "\"");

        String reversed = reverseString(INPUT_STRING);
        System.out.println("Reversed String: \"" + reversed + "\"");

        boolean isPalindrome = checkPalindrome(INPUT_STRING, reversed);

        displayResult(INPUT_STRING, isPalindrome);

        System.out.println("\nProgram exiting...");
    }


    private static String reverseString(String str) {
        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            // Get character at current position
            char currentChar = str.charAt(i);

            reversed = reversed + currentChar;
        }

        return reversed;
    }


    private static boolean checkPalindrome(String original, String reversed) {
        return original.equals(reversed);
    }

    private static void displayResult(String str, boolean isPalindrome) {
        System.out.print("Result: \"" + str + "\" is ");

        if (isPalindrome) {
            System.out.println("a PALINDROME.");
        } else {
            System.out.println("NOT a palindrome.");
        }
    }
}
