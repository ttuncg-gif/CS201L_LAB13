import java.util.*;

public class Sorts {

    private static SortStats stats; // pointer to current stats object

    public static void setStats(SortStats s) {
        stats = s;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        stats.swaps++;
    }

    // -----------------------------------------
    // SELECTION SORT
    // -----------------------------------------
    public static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            stats.loops++;
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                stats.loops++;
                stats.comparisons++;
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(arr, i, minIndex);
            }
        }
    }

    // -----------------------------------------
    // INSERTION SORT
    // -----------------------------------------
    public static void insertionSort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            stats.loops++;
            int key = arr[i];
            int j = i - 1;

            while (j >= 0) {
                stats.loops++;
                stats.comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    stats.swaps++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }

    // -----------------------------------------
    // BUBBLE SORT
    // -----------------------------------------
    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            stats.loops++;
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                stats.loops++;
                stats.comparisons++;
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped)
                break; // optimization
        }
    }

    // -----------------------------------------
    // MERGE SORT
    // -----------------------------------------
    public static void mergeSort(int[] arr) {
        mergeRec(arr, 0, arr.length - 1);
    }

    private static void mergeRec(int[] arr, int left, int right) {
        stats.loops++;
        if (left >= right)
            return;

        int mid = (left + right) / 2;
        mergeRec(arr, left, mid);
        mergeRec(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private static void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            stats.loops++;
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            stats.loops++;
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            stats.loops++;
            stats.comparisons++;
            if (L[i] <= R[j])
                arr[k++] = L[i++];
            else
                arr[k++] = R[j++];
        }

        while (i < n1) {
            stats.loops++;
            arr[k++] = L[i++];
        }
        while (j < n2) {
            stats.loops++;
            arr[k++] = R[j++];
        }
    }

    // -----------------------------------------
    // QUICK SORT
    // -----------------------------------------
    public static void quickSort(int[] arr) {
        quickRec(arr, 0, arr.length - 1);
    }

    private static void quickRec(int[] arr, int low, int high) {
        stats.loops++;
        if (low < high) {
            int p = partition(arr, low, high);
            quickRec(arr, low, p - 1);
            quickRec(arr, p + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[(low + high) / 2];
        int i = low;
        int j = high;

        while (i <= j) {
            stats.loops++;
            while (arr[i] < pivot) {
                stats.comparisons++;
                i++;
            }
            while (arr[j] > pivot) {
                stats.comparisons++;
                j--;
            }
            if (i <= j) {
                stats.comparisons++;
                swap(arr, i, j);
                i++;
                j--;
            }
        }
        return i;
    }
}
