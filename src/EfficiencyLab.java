import java.util.Arrays;
import java.util.Locale;

public class EfficiencyLab {

    // You don't need to edit this file. Run it after CheckCounts says every line PASSES.

    static final String[] SORTS = {"bubble", "selection", "insertion", "merge"};
    static final int[] SIZES = {1250, 2500, 5000, 10000, 20000};
    static final int TRIALS = 5;            // each timing is the median of this many runs
    static final int SEARCH_REPEATS = 2000; // searches are too fast to time once, so we repeat them

    public static void main(String[] args) throws Exception {
        int[] random = DataLoader.load("data/random.txt");
        int[] nearlySorted = DataLoader.load("data/nearly-sorted.txt");
        int[] targets = DataLoader.load("data/targets.txt");

        // Binary search needs sorted data, so the searches use a sorted copy.
        int[] sorted = random.clone();
        Sorts.mergeSort(sorted);

        warmUp(random, sorted, targets);

        // Experiment A: different algorithms, same data
        System.out.println("Experiment A: different sorts on the same data (random), growing n");
        System.out.println();
        System.out.printf("%-10s %8s %14s %12s%n", "algorithm", "n", "comparisons", "time (ms)");
        System.out.println("-".repeat(47));
        for (String alg : SORTS) {
            for (int n : SIZES) {
                long[] r = runSort(alg, random, n);
                System.out.println(String.format(Locale.CANADA, "%-10s %,8d %,14d %,12.3f",
                        alg, n, r[0], r[1] / 1_000_000.0));
            }
            System.out.println();
        }

        // Experiment B: same algorithm, different data
        System.out.println("Experiment B: each sort on random vs nearly sorted data, n = 20,000");
        System.out.println();
        System.out.printf("%-10s %-14s %14s %12s%n", "algorithm", "data", "comparisons", "time (ms)");
        System.out.println("-".repeat(53));
        for (String alg : SORTS) {
            long[] r = runSort(alg, random, 20000);
            long[] ns = runSort(alg, nearlySorted, 20000);
            System.out.println(String.format(Locale.CANADA, "%-10s %-14s %,14d %,12.3f",
                    alg, "random", r[0], r[1] / 1_000_000.0));
            System.out.println(String.format(Locale.CANADA, "%-10s %-14s %,14d %,12.3f",
                    "", "nearly sorted", ns[0], ns[1] / 1_000_000.0));
            System.out.println();
        }

        // Experiment C: linear vs binary search
        System.out.println("Experiment C: linear vs binary search, all " + targets.length + " targets, growing n");
        System.out.println();
        System.out.printf("%-10s %8s %14s %12s%n", "algorithm", "n", "comparisons", "time (us)");
        System.out.println("-".repeat(47));
        for (String alg : new String[] {"linear", "binary"}) {
            for (int n : SIZES) {
                long[] r = runSearch(alg, sorted, n, targets);
                System.out.println(String.format(Locale.CANADA, "%-10s %,8d %,14d %,12.3f",
                        alg, n, r[0], r[1] / 1_000.0));
            }
            System.out.println();
        }
    }

    // Sorts the first n values of data. Returns {comparisons, median time in nanoseconds}.
    static long[] runSort(String alg, int[] data, int n) {
        long[] times = new long[TRIALS];
        for (int t = 0; t < TRIALS; t++) {
            int[] a = Arrays.copyOf(data, n);   // a fresh copy, so every run sorts the same input
            Sorts.resetCounters();

            long start = 0;
            long end = 0;
            start = System.nanoTime();
            sortWith(alg, a);
            end = System.nanoTime();
            times[t] = end - start;

            if (!isSorted(a)) {
                System.out.println("WARNING: " + alg + " did not sort the array. Check your changes to Sorts.java.");
            }
        }
        return new long[] {Sorts.comparisons, median(times)};
    }

    // Searches the first n values of a sorted array for every target.
    // Returns {comparisons, median time in nanoseconds for one pass through all the targets}.
    static long[] runSearch(String alg, int[] sorted, int n, int[] targets) {
        int[] a = Arrays.copyOf(sorted, n);

        // Counts: one pass through all the targets
        Searches.resetCounters();
        for (int target : targets) {
            searchWith(alg, a, target);
        }
        long comparisons = Searches.comparisons;

        // Time: repeat all the targets many times, then divide
        long[] times = new long[TRIALS];
        for (int t = 0; t < TRIALS; t++) {
            long start = 0;
            long end = 0;
            start = System.nanoTime();
            for (int r = 0; r < SEARCH_REPEATS; r++) {
                for (int target : targets) {
                    searchWith(alg, a, target);
                }
            }
            end = System.nanoTime();
            times[t] = (end - start) / SEARCH_REPEATS;
        }
        return new long[] {comparisons, median(times)};
    }

    // ---------- Helpers (no changes needed below this line) ----------

    static void sortWith(String alg, int[] a) {
        if (alg.equals("bubble")) Sorts.bubbleSort(a);
        else if (alg.equals("selection")) Sorts.selectionSort(a);
        else if (alg.equals("insertion")) Sorts.insertionSort(a);
        else Sorts.mergeSort(a);
    }

    static int searchWith(String alg, int[] a, int target) {
        if (alg.equals("linear")) return Searches.linearSearch(a, target);
        return Searches.binarySearch(a, target);
    }

    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) return false;
        }
        return true;
    }

    static long median(long[] values) {
        long[] copy = values.clone();
        Arrays.sort(copy);
        return copy[copy.length / 2];
    }

    // Java speeds code up after it has run a few times, so the first run is always slow.
    // This runs everything once at a small size and throws the results away.
    static void warmUp(int[] random, int[] sorted, int[] targets) {
        for (int k = 0; k < 5; k++) {
            for (String alg : SORTS) {
                sortWith(alg, Arrays.copyOf(random, 3000));
            }
            for (int r = 0; r < 500; r++) {
                for (int target : targets) {
                    searchWith("linear", sorted, target);
                    searchWith("binary", sorted, target);
                }
            }
        }
    }
}
