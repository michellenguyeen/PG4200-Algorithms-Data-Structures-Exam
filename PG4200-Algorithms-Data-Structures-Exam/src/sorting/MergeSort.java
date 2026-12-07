package sorting;

public class MergeSort {

    private static int mergeCount = 0;

    public static int getMergeCount() {
        return mergeCount;
    }

    public static void resetMergeCount() {
        mergeCount = 0;
    }

    public static void mergeSort(double[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(double[] arr, int left, int mid, int right) {
        mergeCount++;

        int leftSze = mid - left + 1;
        int rightSze = right - mid;

        double[] leftArr = new double[leftSze];
        double[] rightArr = new double[rightSze];

        for (int i = 0; i < leftSze; i++)
            leftArr[i] = arr[left + i];

        for (int j = 0; j < rightSze; j++)
            rightArr[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < leftSze && j < rightSze) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < leftSze) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < rightSze) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    public static void shuffle(double[] arr) {
        java.util.Random rand = new java.util.Random();

        for (int i = arr.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            Utility.swap(arr, i, j);
        }
    }
}
