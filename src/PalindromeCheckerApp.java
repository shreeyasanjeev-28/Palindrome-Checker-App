import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PalindromeCheckerApp {


    private static final String INPUT_STRING = "racecar";


    public static void main(String[] args) {
        System.out.println("=== UC6: Queue + Stack Based Palindrome Check ===\n");

        System.out.println("Input String: \"" + INPUT_STRING + "\"");

        String normalized = INPUT_STRING.toLowerCase();
        System.out.println("Normalized String: \"" + normalized + "\"");

        boolean isPalindrome = checkPalindromeWithQueueAndStack(normalized);

        displayResult(INPUT_STRING, isPalindrome);

        System.out.println("\nProgram exiting...");
    }


    private static boolean checkPalindromeWithQueueAndStack(String str) {
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        System.out.println("\n--- Phase 1: Populating Queue and Stack ---\n");

        System.out.println("Enqueuing and Pushing all characters:");
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            queue.offer(currentChar);
            stack.push(currentChar);
            System.out.printf("  '%c' → Enqueued to Queue | Pushed to Stack%n", currentChar);
        }

        System.out.println("\nQueue (FIFO) contents: " + queue);
        System.out.println("Stack (LIFO) contents: " + stack);

        System.out.println("\n--- Phase 2: Comparing Queue (FIFO) vs Stack (LIFO) ---\n");
        System.out.println("Queue: First In → First Out (Front → Rear)");
        System.out.println("Stack: Last In  → First Out (Top)");
        System.out.println("\nComparison Table:");
        System.out.println("+--------+--------+--------+--------+");
        System.out.println("| Step   | Dequeue | Pop    | Match? |");
        System.out.println("+--------+--------+--------+--------+");

        boolean allMatch = true;
        int step = 0;

        while (!queue.isEmpty()) {
            char queueChar = queue.poll();   // Dequeue from front (FIFO)
            char stackChar = stack.pop();    // Pop from top (LIFO)
            step++;

            boolean match = (queueChar == stackChar);
            if (!match) {
                allMatch = false;
            }

            System.out.printf("| %-6d | '%c'     | '%c'    | %-6s |%n",
                    step, queueChar, stackChar, match ? "✓" : "✗");

            if (!match) {
                System.out.printf("    → Mismatch at step %d: Queue='%c' vs Stack='%c'%n",
                        step, queueChar, stackChar);
            }
        }

        System.out.println("+--------+--------+--------+--------+");

        // STEP 3: Display conclusion
        System.out.println("\n--- Phase 3: Conclusion ---\n");
        System.out.println("Queue (FIFO) output order: ");
        System.out.println("  → " + getQueueOrder(str));
        System.out.println("Stack (LIFO) output order: ");
        System.out.println("  → " + getStackOrder(str));
        System.out.println("\nFor a palindrome, both orders should produce identical comparisons.");
        System.out.println("All characters matched: " + allMatch);

        return allMatch;
    }

    private static String getQueueOrder(String str) {
        Queue<Character> queue = new LinkedList<>();
        for (char c : str.toCharArray()) {
            queue.offer(c);
        }

        StringBuilder sb = new StringBuilder();
        while (!queue.isEmpty()) {
            sb.append(queue.poll());
            if (!queue.isEmpty()) {
                sb.append(" → ");
            }
        }
        return sb.toString();
    }

    private static String getStackOrder(String str) {
        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            stack.push(c);
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
            if (!stack.isEmpty()) {
                sb.append(" → ");
            }
        }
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