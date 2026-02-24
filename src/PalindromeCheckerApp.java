import java.util.ArrayDeque;
import java.util.Deque;

public class PalindromeCheckerApp {

    private static final String INPUT_STRING = "racecar";


    public static void main(String[] args) {
        System.out.println("=== UC7: Deque-Based Palindrome Check ===\n");

        System.out.println("Input String: \"" + INPUT_STRING + "\"");

        String normalized = INPUT_STRING.toLowerCase();
        System.out.println("Normalized String: \"" + normalized + "\"");

        boolean isPalindrome = checkPalindromeWithDeque(normalized);

        displayResult(INPUT_STRING, isPalindrome);

        System.out.println("\nProgram exiting...");
    }

    private static boolean checkPalindromeWithDeque(String str) {
        Deque<Character> deque = new ArrayDeque<>();

        System.out.println("\n--- Phase 1: Inserting Characters into Deque ---\n");

        System.out.println("Adding characters to Deque:");
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            deque.addLast(currentChar);
            System.out.printf("  addLast('%c') → Deque: %s%n", currentChar, dequeToString(deque));
        }

        System.out.println("\nDeque after insertion: " + dequeToString(deque));
        System.out.println("Front element: '" + deque.getFirst() + "'");
        System.out.println("Rear element: '" + deque.getLast() + "'");

        System.out.println("\n--- Phase 2: Comparing Front vs Rear ---\n");
        System.out.println("Deque: Double Ended Queue - can remove from both ends");
        System.out.println("\nComparison Table:");
        System.out.println("+--------+--------+--------+--------+--------+");
        System.out.println("| Step   | Front  | Rear   | Match? | Size   |");
        System.out.println("+--------+--------+--------+--------+--------+");

        boolean allMatch = true;
        int step = 0;

        while (deque.size() > 1) {
            char frontChar = deque.removeFirst();
            char rearChar = deque.removeLast();
            step++;

            boolean match = (frontChar == rearChar);
            if (!match) {
                allMatch = false;
            }

            int remainingSize = deque.size();
            System.out.printf("| %-6d | '%c'    | '%c'    | %-6s | %-6d |%n",
                    step, frontChar, rearChar, match ? "✓" : "✗", remainingSize);

            if (!match) {
                System.out.printf("    → Mismatch: Front='%c' vs Rear='%c'%n",
                        frontChar, rearChar);
            }
        }

        System.out.println("+--------+--------+--------+--------+--------+");

        if (deque.size() == 1) {
            System.out.printf("  → Single middle character remaining: '%c' (no comparison needed)%n",
                    deque.getFirst());
        }

        System.out.println("\n--- Phase 3: Conclusion ---\n");
        System.out.println("Deque is now " + (deque.isEmpty() ? "empty" : "has one element"));
        System.out.println("All front-rear pairs matched: " + allMatch);

        return allMatch;
    }

    private static String dequeToString(Deque<Character> deque) {
        StringBuilder sb = new StringBuilder("[");
        int index = 0;
        for (char c : deque) {
            sb.append("'").append(c).append("'");
            if (index < deque.size() - 1) {
                sb.append(", ");
            }
            index++;
        }
        sb.append("]");
        return sb.toString();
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