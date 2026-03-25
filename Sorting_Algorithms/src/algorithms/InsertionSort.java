package algorithms;
import models.Stats;

public class InsertionSort {
    public static Stats sort(int[] arr, String dataType) {
        Stats stats = new Stats("Insertion Sort", dataType, arr.length);

        System.gc();
        long startMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long startTime = System.nanoTime();

        for (int i = 1; i < arr.length; ++i) {
            int key = arr[i];
            int j = i - 1;

            stats.comparisons++;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
                stats.swaps++; // Tracking element shifts as swaps
                if (j >= 0) stats.comparisons++; // Track while-loop comparisons
            }
            arr[j + 1] = key;
        }

        stats.timeNs = System.nanoTime() - startTime;
        stats.memoryUsedBytes = Math.max(0, (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) - startMem);

        return stats;
    }
}