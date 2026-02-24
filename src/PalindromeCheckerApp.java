public class PalindromeCheckerApp {

    private static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }

        @Override
        public String toString() {
            return "'" + data + "'";
        }
    }


    private static final String INPUT_STRING = "racecar";


    public static void main(String[] args) {
        System.out.println("=== UC8: Singly Linked List Palindrome Check ===\n");

         System.out.println("Input String: \"" + INPUT_STRING + "\"");

        String normalized = INPUT_STRING.toLowerCase();
        System.out.println("Normalized String: \"" + normalized + "\"");

        Node head = stringToLinkedList(normalized);
        System.out.println("\n--- Phase 1: String to Linked List ---");
        System.out.println("Linked List: " + linkedListToString(head));
        printLinkedListVisual(head);

        System.out.println("\n--- Phase 2: Find Middle (Fast & Slow Pointers) ---");
        Node middle = findMiddle(head);
        System.out.println("Middle Node: " + middle + " (at position " + getPosition(head, middle) + ")");

        System.out.println("\n--- Phase 3: Reverse Second Half In-Place ---");
        Node secondHalf = reverseLinkedList(middle);
        System.out.println("Reversed Second Half: " + linkedListToString(secondHalf));
        printLinkedListVisual(head);

        System.out.println("\n--- Phase 4: Compare Halves ---");
        boolean isPalindrome = compareHalves(head, secondHalf);


        displayResult(INPUT_STRING, isPalindrome);

        System.out.println("\nProgram exiting...");
    }


    private static Node stringToLinkedList(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }

        Node head = new Node(str.charAt(0));
        Node current = head;

        for (int i = 1; i < str.length(); i++) {
            Node newNode = new Node(str.charAt(i));
            current.next = newNode;
            current = newNode;
        }

        return head;
    }


    private static Node findMiddle(Node head) {
        if (head == null) {
            return null;
        }

        Node slow = head;
        Node fast = head;

        System.out.println("Fast/Slow Pointer Traversal:");
        System.out.println("  Start: slow=" + head + ", fast=" + head);

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            System.out.printf("  Step:   slow=%s, fast=%s%n",
                    slow, fast);
        }

        System.out.printf("  End:    slow=%s (middle found)%n", slow);
        return slow;
    }


    private static Node reverseLinkedList(Node head) {
        Node prev = null;
        Node current = head;
        Node next = null;

        System.out.println("\nReversal Process:");
        int step = 0;

        while (current != null) {
            next = current.next;
            current.next = prev;
            System.out.printf("  Step %d: current=%s, prev=%s, next=%s, list=%s%n",
                    step++, current, prev,
                    next != null ? next : "null",
                    linkedListToString(current));
            prev = current;
            current = next;
        }

        System.out.println("Reversed List Head: " + prev);
        return prev;
    }


    private static boolean compareHalves(Node firstHalf, Node secondHalf) {
        System.out.println("\nComparison Table:");
        System.out.println("+--------+--------+--------+");
        System.out.println("| First  | Second | Match? |");
        System.out.println("+--------+--------+--------+");

        Node first = firstHalf;
        Node second = secondHalf;
        boolean allMatch = true;
        int step = 0;

        while (second != null) {
            boolean match = (first.data == second.data);
            if (!match) {
                allMatch = false;
            }

            System.out.printf("| '%c'    | '%c'    | %-6s |%n",
                    first.data, second.data, match ? "✓" : "✗");

            if (!match) {
                System.out.printf("    → Mismatch: first='%c' vs second='%c'%n",
                        first.data, second.data);
            }

            first = first.next;
            second = second.next;
            step++;
        }

        System.out.println("+--------+--------+--------+");
        System.out.println("All comparisons matched: " + allMatch);

        return allMatch;
    }


    private static String linkedListToString(Node head) {
        if (head == null) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        Node current = head;

        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }

        sb.append("]");
        return sb.toString();
    }


    private static void printLinkedListVisual(Node head) {
        System.out.print("  Visual: ");
        Node current = head;

        while (current != null) {
            System.out.print("[ " + current.data + " ]");
            if (current.next != null) {
                System.out.print(" → ");
            }
            current = current.next;
        }
        System.out.println(" → null");
    }


    private static int getPosition(Node head, Node target) {
        int pos = 0;
        Node current = head;
        while (current != null) {
            if (current == target) {
                return pos;
            }
            current = current.next;
            pos++;
        }
        return -1;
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