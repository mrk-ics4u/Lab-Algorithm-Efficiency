public class Sorts {

    // Counter shared by every sort. EfficiencyLab resets them before each run.
    // TODO: add comparisons++ on the line above each comparison listed in the README.
    public static long comparisons = 0;

    public static void resetCounters() {
        comparisons = 0;
    }

    // Bubble sort: compare neighbours, swap if out of order, stop early if a pass makes no swaps.
    public static void bubbleSort(int[] a) {
        for (int pass = 0; pass < a.length - 1; pass++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - pass; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    // Selection sort: find the smallest value in the unsorted part, swap it to the front.
    public static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min]) {
                    min = j;
                }
            }
            int temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }
    }

    // Insertion sort: shift larger values right until the key fits.
    public static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0) {
                if (a[j] <= key) {
                    break;
                }
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    // Merge sort (bottom-up, no recursion): merge runs of size 1, then 2, then 4, ...
    public static void mergeSort(int[] a) {
        int n = a.length;
        for (int width = 1; width < n; width *= 2) {
            for (int lo = 0; lo < n - width; lo += 2 * width) {
                int mid = lo + width - 1;
                int hi = Math.min(lo + 2 * width - 1, n - 1);
                merge(a, lo, mid, hi);
            }
        }
    }

    // Merge the sorted runs a[lo..mid] and a[mid+1..hi].
    private static void merge(int[] a, int lo, int mid, int hi) {
        int[] temp = new int[hi - lo + 1];
        int i = lo;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= hi) {
            if (a[i] <= a[j]) {
                temp[k] = a[i];
                i++;
            } else {
                temp[k] = a[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = a[i];
            i++;
            k++;
        }
        while (j <= hi) {
            temp[k] = a[j];
            j++;
            k++;
        }
        for (k = 0; k < temp.length; k++) {
            a[lo + k] = temp[k];
        }
    }
}
