package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;

/*
* Given two integer arrays nums1 and nums2, return an array of their intersection. Each element in the result must appear as many times as it shows in both arrays and you may return the result in any order.



Example 1:

Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2,2]
Example 2:

Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [4,9]
Explanation: [9,4] is also accepted.
*
* */
public class Intersaction {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(intersect(new int[] {4,9,5}, new int[] {9,4,9,8,4})));
    }

    public static int [] intersect(int[] nums1, int[] nums2) {
        List<Integer> hashSet = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums1.length;i++){
            hashSet.add(nums1[i]);
        }
        for(int j=0;j<nums2.length;j++){
            if(hashSet.contains(nums2[j])){
                list.add(nums2[j] );
                hashSet.remove(nums2[j]);
            }
        }
        int[] arr =new int[list.size()];
        for (int i = 0; i < list.size(); i++) { // not done
            arr[i]= list.get(i);
        }
        return arr;
    }
}
