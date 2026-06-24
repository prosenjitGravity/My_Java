package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


/*
* Given an array nums of size n, return the majority element.

The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
Example 1:

Input: nums = [3,2,3]
Output: 3
Example 2:

Input: nums = [2,2,1,1,1,2,2]
Output: 2

* */
public class Majority_Element {
    public static void main(String[] args){
        System.out.println(majorityElement(new int[]{2,2,1,1,1,2,2}));
    }


   static public int majorityElement(int[] nums) {
        for(int i=0;i<nums.length;i++){
            int count=1;
            for (int j=i+1;j<nums.length;j++){
                if (nums[i]== nums[j]){
                    count++;
                }
            }
            if(count > (nums.length/2)){
                return nums[i];
            }
        }
        return -1;
    }
}
