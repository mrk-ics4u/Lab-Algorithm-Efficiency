public class CheckCounts {

    // Run this after Part 1 to check your counter on small arrays.
    // Every line should say PASS before you move on to EfficiencyLab.

    static int passed = 0;
    static int total = 0;

    public static void main(String[] args) {
        System.out.println("Sorting {5, 2, 9, 1, 7, 3}");
        checkSort("bubble", 14);
        checkSort("selection", 15);
        checkSort("insertion", 11);
        checkSort("merge", 11);

        System.out.println();
        System.out.println("Searching {2, 5, 8, 12, 16, 23, 38, 56, 72, 91}");
        checkSearch("linear", 23, 6);
        checkSearch("binary", 23, 5);
        checkSearch("linear", 4, 10);
        checkSearch("binary", 4, 6);
        checkSearch("binary", 91, 7);

        System.out.println();
        System.out.println(passed + " of " + total + " checks passed.");
    }

    static void checkSort(String alg, long expectedComparisons) {
        int[] a = {5, 2, 9, 1, 7, 3};
        Sorts.resetCounters();
        EfficiencyLab.sortWith(alg, a);
        report(alg + " sort comparisons", expectedComparisons, Sorts.comparisons);
        if (!EfficiencyLab.isSorted(a)) {
            System.out.println("  WARNING: " + alg + " sort no longer sorts correctly.");
        }
    }

    static void checkSearch(String alg, int target, long expectedComparisons) {
        int[] a = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        Searches.resetCounters();
        EfficiencyLab.searchWith(alg, a, target);
        report(alg + " search for value of " + target , expectedComparisons, Searches.comparisons);
    }

    static void report(String label, long expected, long actual) {
        total++;
        if (expected == actual) {
            passed++;
            System.out.println("  PASS  " + label + ": " + actual + " comparisons needed.");
        } else {
            System.out.println("  FAIL  " + label + ": expected " + expected + " comparisons, got " + actual);
        }
    }
}
