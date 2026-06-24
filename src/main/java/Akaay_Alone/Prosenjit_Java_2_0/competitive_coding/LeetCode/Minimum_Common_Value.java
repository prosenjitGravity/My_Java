package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


import java.util.ArrayList;
import java.util.Collections;

/*
* Given two integer arrays nums1 and nums2, sorted in non-decreasing order, return the minimum integer common to both arrays. If there is no common integer amongst nums1 and nums2, return -1.

Note that an integer is said to be common to nums1 and nums2 if both arrays have at least one occurrence of that integer.



Example 1:

Input: nums1 = [1,2,3], nums2 = [2,4]
Output: 2
Explanation: The smallest element common to both arrays is 2, so we return 2.
Example 2:

Input: nums1 = [1,2,3,6], nums2 = [2,3,4,5]
Output: 2
Explanation: There are two common elements in the array 2 and 3 out of which 2 is the smallest, so 2 is returned.
* */
public class Minimum_Common_Value {
    public static void main(String[] args) {
        System.out.println(getCommon(new int[]{1, 2, 3, 6}, new int[]{3, 4, 6}));
        System.out.println(getCommon3(new int[]{1,2,2,1},new int[]{2,2}));
    }

    static public int getCommon(int[] nums1, int[] nums2) {    // TLE
        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    list.add(nums1[i]);
                }
            }
        }
        Collections.sort(list);
        return list.get(0);
    }

    //    process 2
    public int getCommon2(int[] nums1, int[] nums2) {
        int s1 = 0, s2 = 0;
        int e1 = nums1.length, e2 = nums2.length;
        while (s1 < e1 && s2 < e2) {
            if (nums1[s1] == nums2[s2]) {
                return nums1[s1];
            } else if (nums1[s1] < nums2[s2]) {
                s1++;
            } else {
                s2++;
            }
        }
        return -1;
    }


    public static ArrayList<Integer> getCommon3(int[] nums1, int[] nums2) {
        int s1 = 0, s2 = 0;
        ArrayList<Integer> list = new ArrayList<>();
        int e1 = nums1.length, e2 = nums2.length;
        while (s1 < e1 && s2 < e2) {
            if (nums1[s1] == nums2[s2]) {
                list.add(nums1[s1]);
            } else if (nums1[s1] < nums2[s2]) {
                s1++;
            } else {
                s2++;
            }
        }
        System.out.println(list);
        return list;
    }
}
