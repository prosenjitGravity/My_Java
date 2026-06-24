package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


/*
*
* 372. Super Pow
Medium
Topics
Companies
Your task is to calculate ab mod 1337 where a is a positive integer and b is an extremely large positive integer given in the form of an array.



Example 1:

Input: a = 2, b = [3]
Output: 8
Example 2:

Input: a = 2, b = [1,0]
Output: 1024
Example 3:

Input: a = 1, b = [4,3,3,8,5,2]
Output: 1
* */
public class Super_Power {
    public static void main(String[] args) {
        System.out.println(superPow(2147483647, new int[]{2,0,0}));
    }

    static public int superPow(int a, int[] b) {
        System.out.println("ex "+returnExponent(b));
        return (int) Math.pow(a,returnExponent(b));
    }

    static int returnExponent(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum * 10 + arr[i];
        }
        return sum;
    }

}
