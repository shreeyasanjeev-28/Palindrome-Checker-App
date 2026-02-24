import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;


public class PalindromeCheckerApp {

      public static void main(String[] args) {
        System.out.println("=== UC12: Strategy Pattern for Palindrome Checking ===\n");

        PalindromeChecker checker = new PalindromeChecker();

        PalindromeStrategy stackStrategy = new StackStrategy();
        PalindromeStrategy dequeStrategy = new DequeStrategy();
        PalindromeStrategy twoPointerStrategy = new TwoPointerStrategy();
        PalindromeStrategy recursiveStrategy = new RecursiveStrategy();

        String[] testInputs = {
                "racecar",
                "A man a plan a canal Panama",
                "hello",
                "level"
        };

        System.out.println("Available Strategies:");
        System.out.println("  1. StackStrategy      – Uses Stack (LIFO) for reversal");
        System.out.println("  2. DequeStrategy      – Uses Deque (double-ended queue)");
        System.out.println("  3. TwoPointerStrategy – Uses char array with two pointers");
        System.out.println("  4. RecursiveStrategy  – Uses recursion and call stack");
        System.out.println();

        for (String input : testInputs) {
            System.out.println("─".repeat(60));
            System.out.println("Input: \"" + input + "\"");
            System.out.println("─".repeat(60));

            checker.setStrategy(stackStrategy);
            boolean result1 = checker.check(input);
            System.out.printf("  StackStrategy:      %s (Data Structure: Stack)%n",
                    result1 ? "PALINDROME ✓" : "NOT a palindrome ✗");

            checker.setStrategy(dequeStrategy);
            boolean result2 = checker.check(input);
            System.out.printf("  DequeStrategy:      %s (Data Structure: Deque)%n",
                    result2 ? "PALINDROME ✓" : "NOT a palindrome ✗");

            checker.setStrategy(twoPointerStrategy);
            boolean result3 = checker.check(input);
            System.out.printf("  TwoPointerStrategy: %s (Data Structure: char[])%n",
                    result3 ? "PALINDROME ✓" : "NOT a palindrome ✗");

            checker.setStrategy(recursiveStrategy);
            boolean result4 = checker.check(input);
            System.out.printf("  RecursiveStrategy:  %s (Data Structure: Call Stack)%n",
                    result4 ? "PALINDROME ✓" : "NOT a palindrome ✗");
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Program exiting...");
    }
}

interface PalindromeStrategy {


    boolean isPalindrome(String input);


    String getName();


    String getDataStructure();
}


class StackStrategy implements PalindromeStrategy {

    @Override
    public boolean isPalindrome(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        String normalized = normalize(input);
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < normalized.length(); i++) {
            stack.push(normalized.charAt(i));
        }

        for (int i = 0; i < normalized.length(); i++) {
            char original = normalized.charAt(i);
            char reversed = stack.pop();
            if (original != reversed) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String getName() {
        return "Stack Strategy";
    }

    @Override
    public String getDataStructure() {
        return "Stack (LIFO)";
    }

    private String normalize(String input) {
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }
}


class DequeStrategy implements PalindromeStrategy {

    @Override
    public boolean isPalindrome(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        String normalized = normalize(input);
        Deque<Character> deque = new ArrayDeque<>();

        for (int i = 0; i < normalized.length(); i++) {
            deque.addLast(normalized.charAt(i));
        }

        while (deque.size() > 1) {
            char front = deque.removeFirst();
            char rear = deque.removeLast();
            if (front != rear) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String getName() {
        return "Deque Strategy";
    }

    @Override
    public String getDataStructure() {
        return "Deque (Double-Ended Queue)";
    }

    private String normalize(String input) {
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }
}


class TwoPointerStrategy implements PalindromeStrategy {

    @Override
    public boolean isPalindrome(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        String normalized = normalize(input);
        char[] chars = normalized.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (chars[left] != chars[right]) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    @Override
    public String getName() {
        return "Two-Pointer Strategy";
    }

    @Override
    public String getDataStructure() {
        return "char[] (Array)";
    }

    private String normalize(String input) {
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }
}

class RecursiveStrategy implements PalindromeStrategy {

    @Override
    public boolean isPalindrome(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        String normalized = normalize(input);
        return checkRecursive(normalized, 0, normalized.length() - 1);
    }

    private boolean checkRecursive(String str, int left, int right) {
        if (left >= right) {
            return true;
        }

        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }

        return checkRecursive(str, left + 1, right - 1);
    }

    @Override
    public String getName() {
        return "Recursive Strategy";
    }

    @Override
    public String getDataStructure() {
        return "Call Stack (Recursion)";
    }

    private String normalize(String input) {
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }
}


class PalindromeChecker {

    private PalindromeStrategy strategy;


    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }


    public PalindromeStrategy getStrategy() {
        return strategy;
    }


    public boolean check(String input) {
        if (strategy == null) {
            throw new IllegalStateException("No strategy set. Call setStrategy() first.");
        }
        return strategy.isPalindrome(input);
    }


    public String getStrategyInfo() {
        if (strategy == null) {
            return "No strategy set";
        }
        return String.format("%s using %s",
                strategy.getName(),
                strategy.getDataStructure());
    }
}