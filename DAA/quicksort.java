package DAA;
import java.util.*;

public class quicksort {

    // ---------- Deterministic Quick Sort (Pivot = Last Element) ----------
    public static void deterministicQuickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = deterministicPartition(arr, low, high);
            deterministicQuickSort(arr, low, pivotIndex - 1);
            deterministicQuickSort(arr, pivotIndex + 1, high);
        }
    }

    public static int deterministicPartition(int[] arr, int low, int high) {
        int pivot = arr[high]; // deterministic pivot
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


    // ---------- Randomized Quick Sort (Pivot chosen randomly) ----------
    public static void randomizedQuickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = randomizedPartition(arr, low, high);
            randomizedQuickSort(arr, low, pivotIndex - 1);
            randomizedQuickSort(arr, pivotIndex + 1, high);
        }
    }

    public static int randomizedPartition(int[] arr, int low, int high) {
        Random rand = new Random();
        int randomPivotIndex = rand.nextInt(high - low + 1) + low;
        swap(arr, randomPivotIndex, high); // move random pivot to end
        return deterministicPartition(arr, low, high);
    }


    // ---------- Utility Function ----------
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void printArray(int[] arr) {
        for (int value : arr)
            System.out.print(value + " ");
        System.out.println();
    }


    // ---------- Main Program ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] arrDet = arr.clone();
        int[] arrRand = arr.clone();

        // Deterministic Quick Sort
        long start1 = System.nanoTime();
        deterministicQuickSort(arrDet, 0, n - 1);
        long end1 = System.nanoTime();

        // Randomized Quick Sort
        long start2 = System.nanoTime();
        randomizedQuickSort(arrRand, 0, n - 1);
        long end2 = System.nanoTime();

        System.out.println("\nSorted using Deterministic Quick Sort:");
        printArray(arrDet);
        System.out.println("Time Taken: " + (end1 - start1) + " ns");

        System.out.println("\nSorted using Randomized Quick Sort:");
        printArray(arrRand);
        System.out.println("Time Taken: " + (end2 - start2) + " ns");

        sc.close();
    }
}

