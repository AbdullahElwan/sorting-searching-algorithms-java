import java.util.*;

/**
 * Sorting & Searching Algorithms Demo
 * Demonstrates: Array Comparisons, Binary Search, Selection Sort, Bubble Sort, Quick Sort
 */
public class Main {

    // ─────────────────────────────────────────────────────────────────────────────
    // Array Comparisons — O(n × m)
    // For each element in B, counts how many elements in A are ≤ to it.
    // ─────────────────────────────────────────────────────────────────────────────
    public static void arrayComparisons(int[] a, int[] b) {
        System.out.print("Comparison Results: ");
        for (int bVal : b) {
            int count = 0;
            for (int aVal : a) {
                if (bVal >= aVal) count++;
            }
            System.out.print(count + " ");
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Binary Search — O(log n)  ⚠ Requires a sorted array
    // Repeatedly halves the search space until the key is found or exhausted.
    // ─────────────────────────────────────────────────────────────────────────────
    public static void binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;   // avoids integer overflow

            if (arr[mid] == key) {
                System.out.println("Found " + key + " at index " + mid);
                return;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println(key + " was not found in the array.");
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Selection Sort — O(n²)
    // Finds the minimum element in the unsorted portion and moves it to the front.
    // ─────────────────────────────────────────────────────────────────────────────
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            swap(arr, minIdx, i);
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Bubble Sort — O(n²)
    // Repeatedly swaps adjacent elements that are out of order.
    // ─────────────────────────────────────────────────────────────────────────────
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j + 1] < arr[j]) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;  // early exit if already sorted
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Quick Sort — O(n log n) average, O(n²) worst
    // Divides the array around a pivot; elements < pivot go left, > go right.
    // ─────────────────────────────────────────────────────────────────────────────
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIdx = partition(arr, low, high);
            quickSort(arr, low, pivotIdx - 1);
            quickSort(arr, pivotIdx + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Utility — in-place swap
    // ─────────────────────────────────────────────────────────────────────────────
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i]   = arr[j];
        arr[j]   = temp;
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Entry Point
    // ─────────────────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Size of Array A: ");
        int m = sc.nextInt();
        System.out.print("Size of Array B: ");
        int n = sc.nextInt();

        int[] a = new int[m];
        int[] b = new int[n];

        System.out.println("Enter elements of A:");
        for (int i = 0; i < m; i++) a[i] = sc.nextInt();

        System.out.println("Enter elements of B:");
        for (int i = 0; i < n; i++) b[i] = sc.nextInt();

        System.out.println("\n-- Array Comparison ---------------------");
        arrayComparisons(a, b);

        System.out.println("\n-- Sorting Array A (Quick Sort) ---------");
        quickSort(a, 0, a.length - 1);
        System.out.println("Sorted A: " + Arrays.toString(a));

        System.out.print("\nEnter value to search in A: ");
        binarySearch(a, sc.nextInt());

        System.out.println("\n-- Sorting Array A (Selection Sort) -----");
        int[] copy1 = Arrays.copyOf(a, a.length);
        selectionSort(copy1);
        System.out.println("Sorted: " + Arrays.toString(copy1));

        System.out.println("\n-- Sorting Array A (Bubble Sort) --------");
        int[] copy2 = Arrays.copyOf(a, a.length);
        bubbleSort(copy2);
        System.out.println("Sorted: " + Arrays.toString(copy2));

        sc.close();
    }
}
