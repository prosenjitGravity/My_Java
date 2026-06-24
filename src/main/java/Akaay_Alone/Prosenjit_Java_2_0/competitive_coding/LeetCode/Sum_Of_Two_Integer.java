package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Sum_Of_Two_Integer {
    static BufferedReader predator= new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args){
        System.out.println(getSum(1,2));
    }
    static  public int getSum(int a, int b) {
        for(int i=0;i<b;i++){
            a++;
        }
        return a;
    }
}
