import sorting.*;

import java.io.IOException;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        try {
            double[] alcoholArray = CSVReader.getCombinedArray();

            // Print chosen column in data set
            System.out.println("Column selected: " + CSVReader.getColumnName("data/winequality-red.csv"));

            // Print total amount of unique alcohol values
            System.out.println("Total number of unique alcohol values: " + alcoholArray.length);

            // First 10 original values
            System.out.println("First 10 original values BEFORE sorting:");
            Utility.printFirstTen(alcoholArray);

            // BUBBLE SORT
            System.out.println("\n----- BUBBLE SORT -----");
            System.out.println("First 10 values AFTER sorting:");
            double[] sortedArray = Arrays.copyOf(alcoholArray, alcoholArray.length);
            BubbleSort.BSOptimized(sortedArray);
            Utility.printFirstTen(sortedArray);

            // INSERTION SORT
            System.out.println("\n\n----- INSERTION SORT -----");
            System.out.println("First 10 values AFTER sorting:");
            sortedArray = Arrays.copyOf(alcoholArray, alcoholArray.length);
            InsertionSort.insertionSort(sortedArray);
            Utility.printFirstTen(sortedArray);

            // MERGE SORT
            System.out.println("\n\n----- MERGE SORT -----");
            System.out.println("First 10 values AFTER sorting:");
            sortedArray = Arrays.copyOf(alcoholArray, alcoholArray.length);
            MergeSort.mergeSort(sortedArray, 0, sortedArray.length - 1);
            Utility.printFirstTen(sortedArray);

            MergeSort.resetMergeCount();
            double[] mergeCopy = Arrays.copyOf(alcoholArray, alcoholArray.length);
            MergeSort.mergeSort(mergeCopy, 0, mergeCopy.length - 1);
            System.out.println("\nMerge operations unsorted: " + MergeSort.getMergeCount());

            MergeSort.resetMergeCount();
            double[] mergeShuffled = Arrays.copyOf(alcoholArray, alcoholArray.length);
            MergeSort.shuffle(mergeShuffled);
            MergeSort.mergeSort(mergeShuffled, 0, mergeShuffled.length - 1);
            System.out.println("Merge operations after shuffle: " + MergeSort.getMergeCount());

            // QUICK SORT
            System.out.println("\n\n----- QUICK SORT (pivot as first element) -----");
            System.out.println("First 10 values AFTER sorting:");
            sortedArray = Arrays.copyOf(alcoholArray, alcoholArray.length);
            QuickSort.resetComparisonCount();
            QuickSort.quickSortFirst(sortedArray, 0, sortedArray.length - 1);
            Utility.printFirstTen(sortedArray);
            System.out.println("Comparisons: " + QuickSort.getComparisonCount());

            System.out.println("\n\n----- QUICK SORT (pivot as last element) -----");
            System.out.println("First 10 values AFTER sorting:");
            sortedArray = Arrays.copyOf(alcoholArray, alcoholArray.length);
            QuickSort.resetComparisonCount();
            QuickSort.quickSortLast(sortedArray, 0, sortedArray.length - 1);
            Utility.printFirstTen(sortedArray);
            System.out.println("Comparisons: " + QuickSort.getComparisonCount());

            System.out.println("\n\n----- QUICK SORT (pivot as random element) -----");
            System.out.println("First 10 values AFTER sorting:");
            sortedArray = Arrays.copyOf(alcoholArray, alcoholArray.length);
            QuickSort.resetComparisonCount();
            QuickSort.quickSortRandom(sortedArray, 0, sortedArray.length - 1);
            Utility.printFirstTen(sortedArray);
            System.out.println("Comparisons: " + QuickSort.getComparisonCount());

            System.out.println("\n\n----- QUICK SORT (pivot as median of three) -----");
            System.out.println("First 10 values AFTER sorting:");
            sortedArray = Arrays.copyOf(alcoholArray, alcoholArray.length);
            QuickSort.resetComparisonCount();
            QuickSort.quickSortMedian(sortedArray, 0, sortedArray.length - 1);
            Utility.printFirstTen(sortedArray);
            System.out.println("Comparisons: " + QuickSort.getComparisonCount());

            // EXECUTION TIME - All algorithms
            System.out.println("\n\n----- EXECUTION TIME (nanoseconds) -----");
            long[] executionTime = Utility.timeTaken(alcoholArray);
            System.out.println("Bubble Sort Non-Optimized: " + executionTime[0]);
            System.out.println("Bubble Sort Optimized:     " + executionTime[1]);
            System.out.println("Insertion Sort:            " + executionTime[2]);
            System.out.println("Merge Sort:                " + executionTime[3]);
            System.out.println("Quick Sort (pivot last):   " + executionTime[4]);
            System.out.println("Quick Sort (pivot first):  " + executionTime[5]);
            System.out.println("Quick Sort (pivot random): " + executionTime[6]);
            System.out.println("Quick Sort pivot (median): " + executionTime[7]);

        } catch (IOException e) {
            System.out.println("Something wrong happened. Error reading the CSV files: " + e.getMessage());
        }
    }
}
