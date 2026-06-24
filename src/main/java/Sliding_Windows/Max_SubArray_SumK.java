package Sliding_Windows;

public class Max_SubArray_SumK {

    public static void main(String[] args) {
        int[] arr = new int[] { 1, 4, 1, 10, 25, 3, 5, 0, 26 };
        int k = 4;
        maxSubarraySumSizeK(arr, k);

    }

    public static void maxSubarraySumSizeK(int[] nums, int k) {
        // Initialize with the smallest possible integer value
        int maxSum = Integer.MIN_VALUE;

        // Loop through each possible starting index i
        for (int i = 0; i <= nums.length - k; i++) {
            int currentSum = 0;

            // Sum the window of size k
            for (int j = i; j < i + k; j++) {
                System.out.print(nums[j] + ",");
                currentSum += nums[j];
            }
            System.out.println("----------------------------------" + currentSum);

            // // Update maxSum if currentSum is larger
            // if (currentSum > maxSum) {
            // maxSum = currentSum;
            // }
        }

        // return maxSum;
    }

}
