package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.GFG;

public class Array_Reverse {
    public static void main(String[] args){
        int[] arr = new int[] {1,2,3,4,5};
        int start =0, end = arr.length-1;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        print(arr);
    }

    static void print(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
