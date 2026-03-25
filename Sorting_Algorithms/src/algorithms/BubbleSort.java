package algorithms;
import models.Stats;

public class BubbleSort {
    public static Stats sort(int[] arr, String dataType) {
        Stats stats = new Stats("Bubble Sort", dataType, arr.length);

        System.gc(); // Request garbage collection before tracking memory
        long startMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long startTime = System.nanoTime();

        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                stats.comparisons++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    stats.swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break; // Optimization for already sorted data
        }

        stats.timeNs = System.nanoTime() - startTime;
        stats.memoryUsedBytes = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) - startMem;

        return stats;
    }
}