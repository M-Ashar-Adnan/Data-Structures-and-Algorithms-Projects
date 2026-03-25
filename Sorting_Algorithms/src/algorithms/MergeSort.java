package algorithms;
import models.Stats;

public class MergeSort {
    public static Stats sort(int[] arr, String dataType) {
        Stats stats = new Stats("Merge Sort", dataType, arr.length);

        System.gc();
        long startMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long startTime = System.nanoTime();

        sortHelper(arr, 0, arr.length - 1, stats);

        stats.timeNs = System.nanoTime() - startTime;
        stats.memoryUsedBytes = Math.max(0, (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) - startMem);

        return stats;
    }

    private static void sortHelper(int[] arr, int left, int right, Stats stats) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            sortHelper(arr, left, mid, stats);
            sortHelper(arr, mid + 1, right, stats);
            merge(arr, left, mid, right, stats);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right, Stats stats) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            stats.comparisons++;
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            stats.swaps++; // Tracking array writes as operations
            k++;
        }
        while (i < n1) { arr[k] = L[i]; i++; k++; stats.swaps++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; stats.swaps++; }
    }
}