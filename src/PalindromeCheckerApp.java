public class PalindromeCheckerApp {

    private static final String INPUT_STRING = "racecar";


    public static void main(String[] args) {
        System.out.println("=== UC4: Character Array Palindrome Check ===\n");

        System.out.println("Input String: \"" + INPUT_STRING + "\"");

        char[] charArray = convertToCharArray(INPUT_STRING);
        System.out.println("Character Array: " + charArrayToString(charArray));

        boolean isPalindrome = checkPalindromeTwoPointer(charArray);

        displayResult(INPUT_STRING, isPalindrome);

        System.out.println("\nProgram exiting...");
    }

    private static char[] convertToCharArray(String str) {

        return str.toCharArray();
    }


    private static boolean checkPalindromeTwoPointer(char[] chars) {
        int left = 0;
        int right = chars.length - 1;

        System.out.println("\n--- Two-Pointer Comparison Process ---");

        while (left < right) {

            char leftChar = chars[left];
            char rightChar = chars[right];

            System.out.printf("  Comparing chars[%d] = '%c' vs chars[%d] = '%c'%n",
                    left, leftChar, right, rightChar);

            if (leftChar == rightChar) {
                System.out.println("    → Match! Moving both pointers inward.");
                left++;
                right--;
            } else {
                System.out.println("    → Mismatch! Not a palindrome.");
                return false;
            }
        }

        System.out.println("--- All comparisons passed! ---\n");
        return true;
    }


    private static String charArrayToString(char[] chars) {
        return new String(chars);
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
