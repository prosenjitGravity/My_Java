package Akaay_Alone.Prosenjit_Java_2_0.Companies.IBM;

import java.util.Arrays;

public class Matrix {
    public static void main(String[] args){
        int arr[][] = {{1,2,3,200},{4,5,6,100},{7,8,9,50}};

        System.out.println(Arrays.deepToString(arr));

        Arrays.sort(arr,(int[] a1,int[] a2)->(getsum(a1)-getsum(a2)));
        Arrays.sort(arr,(int[] a1,int[] a2)->(a1[a1.length-1] - a2[a2.length-1]));
        System.out.println(Arrays.deepToString(arr));
    }

    public static int getsum(int[] arr) {
        int sum =0;
        for(int x : arr){
            sum=sum+x;
        }
        return sum;
    }
}
