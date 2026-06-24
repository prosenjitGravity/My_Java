package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


import java.util.Arrays;

/*
Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.

Note that you must do this in-place without making a copy of the array.



Example 1:

Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]
Example 2:

Input: nums = [0]
Output: [0]
* */
public class Move_Zeroes_283 {
    public static void main(String[] args) {
        moveZeroes(new int[]{1, 0});
    }

    static public void moveZeroes(int[] nums) {
        if(nums.length == 0 || nums.length == 1){
            return ;
        }
        int nonZero = 0;
        int zero = 0;
        while (nonZero < nums.length) {
            if (nums[nonZero] != 0) {
               int temp =nums[nonZero];
                nums[nonZero]= nums[zero];
                nums[zero] = temp;
                nonZero++;
                zero++;
            } else {
                nonZero++;
            }
        }
        System.out.println(Arrays.toString(nums));
    }
}
