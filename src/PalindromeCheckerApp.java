public class PalindromeCheckerApp {


    private static final String INPUT_STRING = "racecar";

    public static void main(String[] args) {
        System.out.println("=== UC9: Recursive Palindrome Check ===\n");

        System.out.println("Input String: \"" + INPUT_STRING + "\"");

        String normalized = INPUT_STRING.toLowerCase();
        System.out.println("Normalized String: \"" + normalized + "\"");

        System.out.println("\n--- Phase 1: Recursive Palindrome Check ---");
        boolean isPalindrome = isPalindromeRecursive(normalized, 0, normalized.length() - 1);

        displayResult(INPUT_STRING, isPalindrome);

        System.out.println("\n--- Phase 2: Call Stack Visualization ---");
        demonstrateCallStack(normalized);

        System.out.println("\nProgram exiting...");
    }

    private static boolean isPalindromeRecursive(String str, int start, int end) {
        // BASE CONDITION 1: If start and end meet or cross, it's a palindrome
        if (start >= end) {
            System.out.printf("  Base Case: start(%d) >= end(%d) → TRUE%n", start, end);
            return true;
        }

        char startChar = str.charAt(start);
        char endChar = str.charAt(end);

        System.out.printf("  Recursive Case: comparing str[%d]='%c' with str[%d]='%c'%n",
                start, startChar, end, endChar);

        if (startChar != endChar) {
            System.out.printf("  Mismatch: '%c' != '%c' → FALSE%n", startChar, endChar);
            return false;
        }

        System.out.printf("  Match: '%c' == '%c' → Recursing with start=%d, end=%d%n",
                startChar, endChar, start + 1, end - 1);

        return isPalindromeRecursive(str, start + 1, end - 1);
    }


    private static void demonstrateCallStack(String str) {
        System.out.println("\nCall Stack Execution for \"" + str + "\":\n");
        System.out.println("┌─────────────────────────────────────────────────────────────────┐");
        System.out.println("│                    CALL STACK (LIFO)                           │");
        System.out.println("├─────────────────────────────────────────────────────────────────┤");
        System.out.println("│                                                                 │");

        int length = str.length();
        int mid = length / 2;

        for (int i = 0; i <= mid; i++) {
            char startChar = str.charAt(i);
            char endChar = str.charAt(length - 1 - i);
            System.out.printf("│  PUSH: isPalindrome(str, start=%d, end=%d)  '%c' vs '%c'%n",
                    i, length - 1 - i, startChar, endChar);
        }

        System.out.println("│                                                                 │");
        System.out.println("│  ... (middle reached, now unwinding the stack) ...             │");
        System.out.println("│                                                                 │");

        for (int i = mid; i >= 0; i--) {
            char startChar = str.charAt(i);
            char endChar = str.charAt(length - 1 - i);
            System.out.printf("│  POP:  isPalindrome(str, start=%d, end=%d)  '%c' == '%c' ✓%n",
                    i, length - 1 - i, startChar, endChar);
        }

        System.out.println("│                                                                 │");
        System.out.println("└─────────────────────────────────────────────────────────────────┘");
        System.out.println("\nResult: All comparisons passed → PALINDROME");
    }


    private static boolean isPalindromeIterative(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static void displayResult(String str, boolean isPalindrome) {
        System.out.print("\nResult: \"" + str + "\" is ");

        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}