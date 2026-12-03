public class Searches {

    // Counter shared by both searches. EfficiencyLab resets them before each run.
    // TODO: add comparisons++ on the line above each comparison listed in the README.
    public static long comparisons = 0;

    public static void resetCounters() {
        comparisons = 0;
    }

    // Linear search: check every element in order. Returns the index, or -1 if not found.
    public static int linearSearch(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Binary search: the array must be sorted. Returns the index, or -1 if not found.
    public static int binarySearch(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[mid] == target) {
                return mid;
            }
            if (a[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
