package runner;

import algorithms.BubbleSort;
import algorithms.SelectionSort;
import algorithms.MergeSort;
import algorithms.InsertionSort;
import algorithms.QuickSort;
import utils.DataGenerator;
import models.Stats;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] sizes = {1000, 5000, 10000, 50000};
        String[] dataTypes = {"Random", "Sorted", "Reverse"};

        try (PrintWriter writer = new PrintWriter(new FileWriter("advanced_benchmarks.csv"))) {
            writer.println("Algorithm,DataType,Size,TimeNs,Comparisons,Swaps,MemoryBytes");

            for (int size : sizes) {
                for (String type : dataTypes) {
                    int[] originalData;
                    if (type.equals("Random")) originalData = DataGenerator.generateRandom(size);
                    else if (type.equals("Sorted")) originalData = DataGenerator.generateSorted(size);
                    else originalData = DataGenerator.generateReverseSorted(size);

                    // Run Bubble Sort
                    int[] bubbleData = Arrays.copyOf(originalData, originalData.length);
                    Stats bubbleStats = BubbleSort.sort(bubbleData, type);
                    writeStats(writer, bubbleStats);

                    // Run Selection Sort
                    int[] selectionData = Arrays.copyOf(originalData, originalData.length);
                    Stats selectionStats = SelectionSort.sort(selectionData, type);
                    writeStats(writer, selectionStats);


                    // Run Insertion Sort
                    int[] insertionData = Arrays.copyOf(originalData, originalData.length);
                    writeStats(writer, InsertionSort.sort(insertionData, type));

                    // Run Merge Sort
                    int[] mergeData = Arrays.copyOf(originalData, originalData.length);
                    writeStats(writer, MergeSort.sort(mergeData, type));

                    // Run Quick Sort
                    int[] quickData = Arrays.copyOf(originalData, originalData.length);
                    writeStats(writer, QuickSort.sort(quickData, type));
                }
            }
            System.out.println("Benchmarking complete. CSV generated.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void writeStats(PrintWriter writer, Stats stats) {
        writer.println(stats.algorithmName + "," + stats.dataType + "," +
                stats.size + "," + stats.timeNs + "," +
                stats.comparisons + "," + stats.swaps + "," + stats.memoryUsedBytes);
    }
}