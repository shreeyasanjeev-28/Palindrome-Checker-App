public class PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("=== UC11: Object-Oriented Palindrome Checker ===\n");

        PalindromeChecker checker = new PalindromeChecker();

        String[] testCases = {
                "racecar",
                "A man a plan a canal Panama",
                "hello",
                "level",
                "Madam, I'm Adam",
                "",
                "a"
        };

        System.out.println("--- Testing PalindromeChecker ---\n");

        for (String testCase : testCases) {
            boolean result = checker.checkPalindrome(testCase);

            displayResult(testCase, result);
        }

        System.out.println("\nProgram exiting...");
    }


    private static void displayResult(String input, boolean isPalindrome) {
        String status = isPalindrome ? "PALINDROME" : "NOT a palindrome";
        String displayInput = input.isEmpty() ? "(empty string)" : "\"" + input + "\"";
        System.out.printf("  %-35s → %s%n", displayInput, status);
    }
}



class PalindromeChecker {


    private Stack<Character> stack;  // Internal data structure for reversal


    public PalindromeChecker() {
        this.stack = new Stack<>();
    }



    public boolean checkPalindrome(String input) {
        if (input == null) {
            return false;
        }

        // Step 1: Normalize the input
        String normalized = normalizeInput(input);

        // Step 2: Check using internal stack-based logic
        return checkWithStack(normalized);
    }


    private String normalizeInput(String input) {
        // Convert to lowercase and remove non-alphanumeric characters
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    boolean checkWithStack(String normalized) {
        stack.clear();

        for (int i = 0; i < normalized.length(); i++) {
            char c = normalized.charAt(i);
            stack.push(c);
        }

        for (int i = 0; i < normalized.length(); i++) {
            char originalChar = normalized.charAt(i);
            char reversedChar = stack.pop();

            if (originalChar != reversedChar) {
                return false;  // Mismatch found
            }
        }

        return true;
    }


    public PalindromeResult analyzePalindrome(String input) {
        if (input == null) {
            return new PalindromeResult(false, "", "", 0, false);
        }

        String normalized = normalizeInput(input);
        boolean isPalindrome = checkWithStack(normalized);

        return new PalindromeResult(
                isPalindrome,
                input,
                normalized,
                normalized.length(),
                normalized.isEmpty()
        );
    }

    public boolean isEmptyOrNull(String input) {
        return input == null || input.trim().isEmpty();
    }
}

class PalindromeResult {

    private final boolean isPalindrome;
    private final String originalInput;
    private final String normalizedInput;
    private final int length;
    private final boolean wasEmpty;

    public PalindromeResult(boolean isPalindrome, String originalInput,
                            String normalizedInput, int length, boolean wasEmpty) {
        this.isPalindrome = isPalindrome;
        this.originalInput = originalInput;
        this.normalizedInput = normalizedInput;
        this.length = length;
        this.wasEmpty = wasEmpty;
    }

    public boolean isPalindrome() {
        return isPalindrome;
    }

    public String getOriginalInput() {
        return originalInput;
    }

    public String getNormalizedInput() {
        return normalizedInput;
    }

    public int getLength() {
        return length;
    }

    public boolean wasEmpty() {
        return wasEmpty;
    }

    @Override
    public String toString() {
        return String.format(
                "PalindromeResult{isPalindrome=%s, original='%s', normalized='%s', length=%d, wasEmpty=%s}",
                isPalindrome, originalInput, normalizedInput, length, wasEmpty
        );
    }
}

class Stack<T> {

    private static final int DEFAULT_CAPACITY = 10;
    private Object[] array;
    private int size;

    public Stack() {
        this.array = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public void push(T element) {
        ensureCapacity();
        array[size++] = element;
    }


    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        T element = (T) array[--size];
        array[size] = null;  // Avoid memory leak
        return element;
    }


    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return (T) array[size - 1];
    }


    public boolean isEmpty() {
        return size == 0;
    }


    public int size() {
        return size;
    }


    public void clear() {
        for (int i = 0; i < size; i++) {
            array[i] = null;
        }
        size = 0;
    }

    private void ensureCapacity() {
        if (size >= array.length) {
            Object[] newArray = new Object[array.length * 2];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}