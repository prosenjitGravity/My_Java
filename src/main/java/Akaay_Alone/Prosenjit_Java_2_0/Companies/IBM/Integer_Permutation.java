package Akaay_Alone.Prosenjit_Java_2_0.Companies.IBM;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class Integer_Permutation {
    public static void main(String[] arg){
        permute(new int[]{1,2,3});
    }

    public static  List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> listOfList = new ArrayList<>();
        for (int i:nums) {
            System.out.println("List "+i);
        }
        return listOfList;
    }

    static void sort(int[] num, int start,int end){

    }
}
