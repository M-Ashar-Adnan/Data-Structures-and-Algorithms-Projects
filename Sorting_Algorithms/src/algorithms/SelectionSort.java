package algorithms;
import models.Stats;

public class SelectionSort {
    public static Stats sort(int[] arr, String dataType) {
        Stats stats = new Stats("Selection Sort", dataType, arr.length);

        System.gc();
        long startMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long startTime = System.nanoTime();

        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                stats.comparisons++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int temp = arr[minIdx];
                arr[minIdx] = arr[i];
                arr[i] = temp;
                stats.swaps++;
            }
        }

        stats.timeNs = System.nanoTime() - startTime;
        stats.memoryUsedBytes = Math.max(0, (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) - startMem);

        return stats;
    }
}