package sorting;

import java.util.Arrays;

public class Utility {

    public static void swap(double[] arr, int i, int j) {
        double temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void printFirstTen(double[] arr) {
        for (int i = 0; i < Math.min(10, arr.length); i++) {
            System.out.print(arr[i] + "  ");
        }
        System.out.println();
    }

    public static long[] timeTaken(double[] arr) {
        double[] nonOptimizedCopy = Arrays.copyOf(arr, arr.length);
        double[] optimizedCopy = Arrays.copyOf(arr, arr.length);
        double[] insertionCopy = Arrays.copyOf(arr, arr.length);
        double[] mergeCopy = Arrays.copyOf(arr, arr.length);
        double[] quickLastCopy = Arrays.copyOf(arr, arr.length);
        double[] quickFirstCopy = Arrays.copyOf(arr, arr.length);
        double[] quickRandomCopy = Arrays.copyOf(arr, arr.length);
        double[] quickMedianCopy = Arrays.copyOf(arr, arr.length);

        long startNon = System.nanoTime();
        BubbleSort.BSNonOptimized(nonOptimizedCopy);
        long nonOptimizedTime = System.nanoTime() - startNon;

        long startOpt = System.nanoTime();
        BubbleSort.BSOptimized(optimizedCopy);
        long optimizedTime = System.nanoTime() - startOpt;

        long startIns = System.nanoTime();
        InsertionSort.insertionSort(insertionCopy);
        long insertionTime = System.nanoTime() - startIns;

        long startMerge = System.nanoTime();
        MergeSort.mergeSort(mergeCopy, 0, mergeCopy.length - 1);
        long mergeTime = System.nanoTime() - startMerge;

        long startQuickLast = System.nanoTime();
        QuickSort.quickSortLast(quickLastCopy, 0, quickLastCopy.length - 1);
        long quickLastTime = System.nanoTime() - startQuickLast;

        long startQuickFirst = System.nanoTime();
        QuickSort.quickSortFirst(quickFirstCopy, 0, quickFirstCopy.length - 1);
        long quickFirstTime = System.nanoTime() - startQuickFirst;

        long startQuickRandom = System.nanoTime();
        QuickSort.quickSortRandom(quickRandomCopy, 0, quickRandomCopy.length - 1);
        long quickRandomTime = System.nanoTime() - startQuickRandom;

        long startQuickMedian = System.nanoTime();
        QuickSort.quickSortMedian(quickMedianCopy, 0, quickMedianCopy.length - 1);
        long quickMedianTime = System.nanoTime() - startQuickMedian;

        return new long[]{nonOptimizedTime, optimizedTime, insertionTime, mergeTime, quickLastTime, quickFirstTime, quickRandomTime, quickMedianTime};
    }
}
