package sorting;

import java.util.Random;

public class QuickSort {

    private static final Random rand = new Random();
    private static int comparisonCount = 0;

    public static int getComparisonCount() {
        return comparisonCount;
    }

    public static void resetComparisonCount() {
        comparisonCount = 0;
    }

    private static int partition(double[] arr, int low, int high) {
        double pivot = arr[low];
        int i = low;

        for (int j = low + 1; j <= high; j++) {
            comparisonCount++;
            if (arr[j] < pivot) {
                i++;
                Utility.swap(arr, i, j);
            }
        }
        Utility.swap(arr, low, i);
        return i;
    }

    public static void quickSortFirst(double[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortFirst(arr, low, pi - 1);
            quickSortFirst(arr, pi + 1, high);
        }
    }

    public static void quickSortLast(double[] arr, int low, int high) {
        if (low < high) {
            Utility.swap(arr, low, high);
            int pi = partition(arr, low, high);
            quickSortLast(arr, low, pi - 1);
            quickSortLast(arr, pi + 1, high);
        }
    }

    public static void quickSortRandom(double[] arr, int low, int high) {
        if (low < high) {
            int randomIndex = low + rand.nextInt(high - low + 1);
            Utility.swap(arr, low, randomIndex);
            int pi = partition(arr, low, high);
            quickSortRandom(arr, low, pi - 1);
            quickSortRandom(arr, pi + 1, high);
        }
    }

    public static void quickSortMedian(double[] arr, int low, int high) {
        if (low < high) {
            int medianIndex = medianOfThree(arr, low, high);
            Utility.swap(arr, low, medianIndex);
            int pi = partition(arr, low, high);
            quickSortMedian(arr, low, pi - 1);
            quickSortMedian(arr, pi + 1, high);
        }
    }

    private static int medianOfThree(double[]arr, int low, int high) {
        int mid = (low + high) / 2;

        double first = arr[low];
        double middle = arr[mid];
        double last = arr[high];

        if ((first <= middle && middle <= last) || (last <= middle && middle <= first)) {
            return mid;
        } else if ((middle <= first && first <= last) || (last <= first && first <= middle)) {
            return low;
        } else {
            return high;
        }
    }
}
