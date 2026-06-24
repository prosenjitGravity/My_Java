package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


/*
* Input: s = "hello"

Output: 13

Explanation:

The ASCII values of the characters in s are: 'h' = 104, 'e' = 101, 'l' = 108, 'o' = 111.
*So, the score of s would be |104 - 101| + |101 - 108| + |108 - 108| + |108 - 111| = 3 + 7 + 0 + 3 = 13.
*
*/
public class Score_ofa_String_3110 {
    public static void main(String[] args) {
        scoreOfString("zaz");
    }

    static public void scoreOfString(String s) {
        int sum = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            System.out.println((int) s.charAt(i));

            int value = (int) s.charAt(i) < (int) s.charAt(i + 1) ? (int) s.charAt(i + 1) - (int) s.charAt(i) : (int) s.charAt(i) - (int) s.charAt(i + 1);
            sum = sum + value;
        }
        System.out.println("sum " + sum);
    }
}
