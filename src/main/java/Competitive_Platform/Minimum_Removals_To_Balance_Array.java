package Competitive_Platform;


/*
3634. Minimum Removals to Balance Array
Medium
Topics
premium lock icon
Companies
Hint
You are given an integer array nums and an integer k.

An array is considered balanced if the value of its maximum element is at most k times the minimum element.

You may remove any number of elements from nums​​​​​​​ without making it empty.

Return the minimum number of elements to remove so that the remaining array is balanced.

Note: An array of size 1 is considered balanced as its maximum and minimum are equal, and the condition always holds true.



Example 1:

Input: nums = [2,1,5], k = 2

Output: 1

Explanation:

Remove nums[2] = 5 to get nums = [2, 1].
Now max = 2, min = 1 and max <= min * k as 2 <= 1 * 2. Thus, the answer is 1.
Example 2:

Input: nums = [1,6,2,9], k = 3

Output: 2

Explanation:

Remove nums[0] = 1 and nums[3] = 9 to get nums = [6, 2].
Now max = 6, min = 2 and max <= min * k as 6 <= 2 * 3. Thus, the answer is 2.
Example 3:

Input: nums = [4,6], k = 2

Output: 0

Explanation:

Since nums is already balanced as 6 <= 4 * 2, no elements need to be removed.*/

import java.util.Arrays;

public class Minimum_Removals_To_Balance_Array {
    public static void main(String[] args) {
        System.out.println(minRemoval(new int[]{1,6,2,9}, 3));
    }

    public static int minRemoval(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int right = 0;
        int ans = 0;
        for (int i = 0; i < n; i++) {

            long limit = (long) nums[i] * k;
            System.out.println("limit : "+limit);
            while ((right < n) && (nums[right] <= limit)) {
                System.out.println("(nums[right] <= limit) : "+(nums[right] <= limit));
                right++;
                System.out.println("right : "+right);
            }
            System.out.println("Iteration : "+(i+1));
            ans = Math.min(ans, n - (right - i));
            System.out.println("ans : "+ans);
        }
        return ans;
    }
}

