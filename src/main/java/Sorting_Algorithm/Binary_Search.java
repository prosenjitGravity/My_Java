package Sorting_Algorithm;

public class Binary_Search {
    public static void main(String[] args) {
        int[] arr = new int[] { 2, 3, 4, 5, 6, 7, 8, 9, 10, 78 };
        int returnValue = binarySearchFn(arr, 9);
        String messaString = returnValue == -1 ? "Search complete: Element not present"
                : "Success: Target found at index " + returnValue;
        System.out.println(messaString);
    }

    public static int binarySearchFn(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int guess = arr[mid];

            if (guess == target) {
                System.out.printf("Search successful: Value %d located at index %d.%n", arr[mid], (mid + 1));
                return mid;
            }
            if (guess > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }

}
