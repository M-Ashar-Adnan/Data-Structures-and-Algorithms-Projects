package algorithms;
import models.Stats;

public class QuickSort {
    public static Stats sort(int[] arr, String dataType) {
        Stats stats = new Stats("Quick Sort", dataType, arr.length);

        System.gc();
        long startMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long startTime = System.nanoTime();

        sortHelper(arr, 0, arr.length - 1, stats);

        stats.timeNs = System.nanoTime() - startTime;
        stats.memoryUsedBytes = Math.max(0, (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) - startMem);

        return stats;
    }

    private static void sortHelper(int[] arr, int low, int high, Stats stats) {
        if (low < high) {
            int pi = partition(arr, low, high, stats);
            sortHelper(arr, low, pi - 1, stats);
            sortHelper(arr, pi + 1, high, stats);
        }
    }

    private static int partition(int[] arr, int low, int high, Stats stats) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            stats.comparisons++;
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                stats.swaps++;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        stats.swaps++;
        return i + 1;
    }
}