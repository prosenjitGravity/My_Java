package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


/*
* Given a non-negative integer c, decide whether there're two integers a and b such that a2 + b2 = c.



Example 1:

Input: c = 5
Output: true
Explanation: 1 * 1 + 2 * 2 = 5
Example 2:

Input: c = 3
Output: false
 */
public class Sum_Of_Square {
    public static void main(String[] args) {
        System.out.println(judgeSquareSum(3));
    }
    static public boolean judgeSquareSum(int c) {
        int sum=0;
        int i=1;
        while(sum < c){
            sum+=(i*i);
            i++;
        }
        return sum == c ? true :false;
    }
}
