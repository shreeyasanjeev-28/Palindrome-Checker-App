import java.util.Stack;

public class PalindromeCheckerApp {

    private static final String INPUT_STRING = "racecar";

    public static void main(String[] args) {
        System.out.println("=== UC5: Stack-Based Palindrome Check ===\n");

        System.out.println("Input String: \"" + INPUT_STRING + "\"");

        String normalized = INPUT_STRING.toLowerCase();
        System.out.println("Normalized String: \"" + normalized + "\"");

        boolean isPalindrome = checkPalindromeWithStack(normalized);

        displayResult(INPUT_STRING, isPalindrome);

        System.out.println("\nProgram exiting...");
    }


    private static boolean checkPalindromeWithStack(String str) {
        Stack<Character> stack = new Stack<>();

        System.out.println("\n--- Stack Operations ---\n");

        System.out.println("PUSH PHASE: Adding all characters to stack");
        System.out.println("Stack initially: " + stack);

        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            stack.push(currentChar);
            System.out.printf("  push('%c') → Stack: %s%n", currentChar, stack);
        }

        System.out.println("\nPOP PHASE: Removing characters (reverses order)");
        StringBuilder reversed = new StringBuilder();

        while (!stack.isEmpty()) {
            char poppedChar = stack.pop();
            reversed.append(poppedChar);
            System.out.printf("  pop() → '%c' | Remaining Stack: %s%n",
                    poppedChar, stack);
        }

        System.out.println("\nReversed String: \"" + reversed.toString() + "\"");

        System.out.println("\nCOMPARISON PHASE:");
        System.out.printf("  Original: \"%s\"%n", str);
        System.out.printf("  Reversed: \"%s\"%n", reversed.toString());

        boolean result = str.equals(reversed.toString());

        System.out.printf("  Match: %b%n", result);

        return result;
    }

    private static void displayResult(String str, boolean isPalindrome) {
        System.out.print("\nResult: \"" + str + "\" is ");

        if (isPalindrome) {
            System.out.println("a PALINDROME.");
        } else {
            System.out.println("NOT a palindrome.");
        }
    }
}
