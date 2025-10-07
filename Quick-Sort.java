import java.util.*;

class QuickSort {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            // Input: Read numbers from the user
            System.out.println("============================");
            System.out.println(" Quick-Sort Visualization ");
            System.out.println("============================");
            System.out.println("Enter numbers separated by spaces:");
            String input = scanner.nextLine();
            String[] inputArray = input.split(" ");
            int[] numbers = Arrays.stream(inputArray).mapToInt(Integer::parseInt).toArray();

            System.out.println("\nInitial Array: " + Arrays.toString(numbers));

            // Perform Quick-Sort with step-by-step visualization
            quickSort(numbers, 0, numbers.length - 1);

            System.out.println("\n============================");
            System.out.println(" Sorted Array: " + Arrays.toString(numbers));
            System.out.println("============================");
        }
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Partition the array and get the pivot index
            int pivotIndex = partition(arr, low, high);

            // Recursively sort the subarrays
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // Choose the last element as the pivot
        int i = low - 1; // Index of smaller element

        System.out.println("\n----------------------------");
        System.out.println("Pivot: " + pivot);
        System.out.println("----------------------------");

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // Swap arr[i] and arr[j]
                swap(arr, i, j);
                System.out.println("Swapping: " + arr[i] + " and " + arr[j]);
                System.out.println("Array after swap: " + Arrays.toString(arr));
            }
        }

        // Swap the pivot element with the element at i+1
        swap(arr, i + 1, high);
        System.out.println("Swapping pivot: " + arr[i + 1] + " and " + arr[high]);
        System.out.println("Array after pivot swap: " + Arrays.toString(arr));

        return i + 1; // Return the pivot index
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}