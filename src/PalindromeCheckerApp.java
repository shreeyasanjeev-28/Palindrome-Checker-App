import java.util.Arrays;

public class PalindromeCheckerApp {

    private static final String INPUT_STRING = "A man a plan a canal Panama";


    public static void main(String[] args) {
        System.out.println("=== UC10: Advanced Palindrome Check (Normalization) ===\n");

        System.out.println("Original Input: \"" + INPUT_STRING + "\"");

        System.out.println("\n--- Phase 1: String Normalization ---");
        String normalized = normalizeString(INPUT_STRING);
        System.out.println("Normalized String: \"" + normalized + "\"");
        System.out.println("Character Array: " + Arrays.toString(normalized.toCharArray()));

        System.out.println("\n--- Phase 2: Two-Pointer Comparison ---");
        boolean isPalindrome = checkPalindromeTwoPointer(normalized);

        displayResult(INPUT_STRING, isPalindrome);

        System.out.println("\nProgram exiting...");
    }


    private static String normalizeString(String str) {
        System.out.println("\nNormalization Steps:");

        String step1 = str.toLowerCase();
        System.out.printf("  Step 1 - Lowercase: \"%s\"%n", step1);


        String step2 = step1.replaceAll("[^a-z0-9]", "");
        System.out.printf("  Step 2 - Remove non-alphanumeric: \"%s\"%n", step2);



        return step2;
    }

    private static boolean checkPalindromeTwoPointer(String str) {
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        System.out.println("\nComparison Table:");
        System.out.println("+--------+--------+--------+--------+");
        System.out.println("| Left   | Right  | Match? | Status |");
        System.out.println("+--------+--------+--------+--------+");

        boolean allMatch = true;
        int step = 0;

        while (left < right) {
            char leftChar = chars[left];
            char rightChar = chars[right];
            step++;

            boolean match = (leftChar == rightChar);
            if (!match) {
                allMatch = false;
            }

            String status = match ? "Match" : "Mismatch!";
            System.out.printf("| '%c'    | '%c'    | %-6s | %-7s |%n",
                    leftChar, rightChar, match ? "✓" : "✗", status);

            if (!match) {
                System.out.printf("    → Failure: chars[%d]='%c' != chars[%d]='%c'%n",
                        left, leftChar, right, rightChar);
            }

            left++;
            right--;
        }

        System.out.println("+--------+--------+--------+--------+");
        System.out.println("All characters matched: " + allMatch);

        return allMatch;
    }

    private static boolean checkPalindromeSimple(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("\nAlternative: StringBuilder Reverse Method");
        System.out.printf("  Original: \"%s\"%n", str);
        System.out.printf("  Reversed: \"%s\"%n", reversed);
        return str.equals(reversed);
    }

    private static void displayResult(String str, boolean isPalindrome) {
        System.out.print("\nResult: \"" + str + "\" is ");

        if (isPalindrome) {
            System.out.println("a PALINDROME (ignoring spaces and case).");
        } else {
            System.out.println("NOT a palindrome.");
        }
    }
}