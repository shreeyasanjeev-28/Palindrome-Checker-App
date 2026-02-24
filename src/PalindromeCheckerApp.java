import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;


public class PalindromeCheckerApp {

    private static final int WARMUP_ITERATIONS = 1000;
    private static final int BENCHMARK_ITERATIONS = 10000;

    private static final String[] TEST_INPUTS = {
            "racecar",
            "A man a plan a canal Panama",
            "Able was I ere I saw Elba",
            "Madam, I'm Adam",
            "Was it a rat I saw",
            "Never odd or even",
            "Do nine men interpret? Nine men, I nod",
            "Aibohphobia",
            "Racecar",
            "level",
    };


    public static void main(String[] args) {
        System.out.println("=== UC13: Performance Comparison of Palindrome Algorithms ===\n");

        PerformanceBenchmark benchmark = new PerformanceBenchmark();

        registerAlgorithms(benchmark);

        System.out.println("Phase 1: Warming up JVM (" + WARMUP_ITERATIONS + " iterations)...\n");
        benchmark.warmup(TEST_INPUTS[0], WARMUP_ITERATIONS);

        System.out.println("Phase 2: Running Benchmarks (" + BENCHMARK_ITERATIONS + " iterations each)...\n");

        for (String input : TEST_INPUTS) {
            System.out.println("─".repeat(70));
            System.out.println("Input: \"" + input + "\" (normalized: \"" + normalize(input) + "\")");
            System.out.println("─".repeat(70));
            benchmark.runBenchmark(input, BENCHMARK_ITERATIONS);
            System.out.println();
        }

        System.out.println("=".repeat(70));
        System.out.println("PERFORMANCE SUMMARY (Fastest to Slowest)");
        System.out.println("=".repeat(70));
        benchmark.displaySummary();

        System.out.println("\nProgram exiting...");
    }


    private static void registerAlgorithms(PerformanceBenchmark benchmark) {
        // Algorithm 1: Two-Pointer (Array-based)
        benchmark.registerAlgorithm("Two-Pointer (Array)", input -> {
            String normalized = normalize(input);
            char[] chars = normalized.toCharArray();
            int left = 0, right = chars.length - 1;
            while (left < right) {
                if (chars[left] != chars[right]) return false;
                left++;
                right--;
            }
            return true;
        });

        benchmark.registerAlgorithm("StringBuilder Reverse", input -> {
            String normalized = normalize(input);
            String reversed = new StringBuilder(normalized).reverse().toString();
            return normalized.equals(reversed);
        });

        benchmark.registerAlgorithm("Stack (LIFO)", input -> {
            String normalized = normalize(input);
            Stack<Character> stack = new Stack<>();
            for (int i = 0; i < normalized.length(); i++) {
                stack.push(normalized.charAt(i));
            }
            for (int i = 0; i < normalized.length(); i++) {
                if (normalized.charAt(i) != stack.pop()) return false;
            }
            return true;
        });

        benchmark.registerAlgorithm("Deque (Double-Ended)", input -> {
            String normalized = normalize(input);
            Deque<Character> deque = new ArrayDeque<>();
            for (int i = 0; i < normalized.length(); i++) {
                deque.addLast(normalized.charAt(i));
            }
            while (deque.size() > 1) {
                if (deque.removeFirst() != deque.removeLast()) return false;
            }
            return true;
        });

        benchmark.registerAlgorithm("Recursive (Call Stack)", input -> {
            String normalized = normalize(input);
            return isPalindromeRecursive(normalized, 0, normalized.length() - 1);
        });

        benchmark.registerAlgorithm("Char Array Compare", input -> {
            String normalized = normalize(input);
            char[] chars = normalized.toCharArray();
            int n = chars.length;
            for (int i = 0; i < n / 2; i++) {
                if (chars[i] != chars[n - 1 - i]) return false;
            }
            return true;
        });
    }


    private static String normalize(String input) {
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }


    private static boolean isPalindromeRecursive(String str, int left, int right) {
        if (left >= right) return true;
        if (str.charAt(left) != str.charAt(right)) return false;
        return isPalindromeRecursive(str, left + 1, right - 1);
    }
}


class PerformanceBenchmark {

    private static class BenchmarkResult {
        String algorithmName;
        long totalTimeNanos;
        long minTimeNanos;
        long maxTimeNanos;
        double avgTimeNanos;
        int iterations;
        boolean isPalindrome;

        BenchmarkResult(String name, int iterations, boolean isPalindrome) {
            this.algorithmName = name;
            this.iterations = iterations;
            this.isPalindrome = isPalindrome;
            this.minTimeNanos = Long.MAX_VALUE;
            this.maxTimeNanos = 0;
            this.totalTimeNanos = 0;
        }
    }

    @FunctionalInterface
    interface PalindromeAlgorithm {
        boolean check(String input);
    }

    private java.util.List<PalindromeAlgorithm> algorithms = new java.util.ArrayList<>();
    private java.util.List<String> algorithmNames = new java.util.ArrayList<>();
    private java.util.Map<String, BenchmarkResult> results = new java.util.LinkedHashMap<>();


    public void registerAlgorithm(String name, PalindromeAlgorithm algorithm) {
        algorithmNames.add(name);
        algorithms.add(algorithm);
    }


    public void warmup(String input, int iterations) {
        System.out.printf("  Warming up with \"%s\"...%n", input);
        for (int i = 0; i < algorithms.size(); i++) {
            for (int j = 0; j < iterations; j++) {
                algorithms.get(i).check(input);
            }
        }
        System.out.println("  Warmup complete.\n");
    }


    public void runBenchmark(String input, int iterations) {
        String normalized = normalize(input);
        boolean expectedResult = checkWithTwoPointer(normalized);

        for (int i = 0; i < algorithms.size(); i++) {
            PalindromeAlgorithm algorithm = algorithms.get(i);
            String name = algorithmNames.get(i);

            results.putIfAbsent(name, new BenchmarkResult(name, iterations, expectedResult));
            BenchmarkResult result = results.get(name);

            for (int j = 0; j < 100; j++) {
                algorithm.check(input);
            }

            long startTime = System.nanoTime();
            for (int j = 0; j < iterations; j++) {
                algorithm.check(input);
            }
            long endTime = System.nanoTime();

            long elapsedNanos = endTime - startTime;
            double avgNanos = (double) elapsedNanos / iterations;

            result.totalTimeNanos += elapsedNanos;
            result.avgTimeNanos = (double) result.totalTimeNanos / iterations;
            if (elapsedNanos < result.minTimeNanos) result.minTimeNanos = elapsedNanos;
            if (elapsedNanos > result.maxTimeNanos) result.maxTimeNanos = elapsedNanos;


            displayResult(name, elapsedNanos, avgNanos, iterations);
        }
    }


    private void displayResult(String name, long totalTime, double avgTime, int iterations) {
        String formattedAvg = formatTime(avgTime);
        String formattedTotal = formatTime(totalTime);
        System.out.printf("  %-25s │ Total: %12s │ Avg: %10s │ %,d iterations%n",
                name, formattedTotal, formattedAvg, iterations);
    }


    public void displaySummary() {
        // Convert results to list and sort by average time
        java.util.List<BenchmarkResult> sortedResults = new java.util.ArrayList<>(results.values());
        sortedResults.sort((a, b) -> Double.compare(a.avgTimeNanos, b.avgTimeNanos));

        double fastestAvg = sortedResults.get(0).avgTimeNanos;

        System.out.println();
        System.out.println("┌────┬────────────────────────────┬────────────┬────────────┬────────────┬─────────┐");
        System.out.println("│ Rank│ Algorithm                  │    Total   │    Avg     │    Min     │  Ratio │");
        System.out.println("├────┼────────────────────────────┼────────────┼────────────┼────────────┼─────────┤");

        int rank = 1;
        for (BenchmarkResult result : sortedResults) {
            String ratio = String.format("%.2fx", result.avgTimeNanos / fastestAvg);
            System.out.printf("│ %-2d │ %-26s │ %10s │ %10s │ %10s │ %7s │%n",
                    rank++,
                    result.algorithmName,
                    formatTime(result.totalTimeNanos),
                    formatTime(result.avgTimeNanos),
                    formatTime(result.minTimeNanos),
                    ratio);
        }
        System.out.println("└────┴────────────────────────────┴────────────┴────────────┴────────────┴─────────┘");
        System.out.println("\n* Ratio shows how much slower each algorithm is compared to the fastest.");
    }


    private String formatTime(double nanos) {
        if (nanos < 1000) {
            return String.format("%.2f ns", nanos);
        } else if (nanos < 1_000_000) {
            return String.format("%.2f µs", nanos / 1000);
        } else {
            return String.format("%.2f ms", nanos / 1_000_000);
        }
    }


    private String normalize(String input) {
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }


    private boolean checkWithTwoPointer(String normalized) {
        char[] chars = normalized.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            if (chars[left] != chars[right]) return false;
            left++;
            right--;
        }
        return true;
    }
}