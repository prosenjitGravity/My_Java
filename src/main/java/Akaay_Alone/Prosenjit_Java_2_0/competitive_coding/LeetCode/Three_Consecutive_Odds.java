package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


/*
* Given an integer array arr, return true if there are three consecutive odd numbers in the array. Otherwise, return false.


Example 1:

Input: arr = [2,6,4,1]
Output: false
Explanation: There are no three consecutive odds.
Example 2:

Input: arr = [1,2,34,3,4,5,7,23,12]
Output: true
Explanation: [5,7,23] are three consecutive odds.
* */
public class Three_Consecutive_Odds {
    public static void main(String[] args){
        System.out.println(threeConsecutiveOdds(new int []{1,2,34,3,4,5,7,23,12}));
    }

    public static boolean threeConsecutiveOdds(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                count++;
                if (count == 3){
                    System.out.println("count  : "+count);
                    System.out.println("arr : "+arr[i]);
                    return true;
                }
            } else {
                count =0;
            }
        }
        return false;
    }

    static boolean checkOdds(int n){
        return n%2 ==0 ? true :false;
    } //not done
}
