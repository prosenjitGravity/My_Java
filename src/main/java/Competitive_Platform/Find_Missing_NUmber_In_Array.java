package Competitive_Platform;

public class Find_Missing_NUmber_In_Array {
    public static void main(String[] args){
//        System.out.println(missingElement(new int[] {1,2,3,5,6}));
        missingElement2(new int[] {1,2,3,5,6});
    }

    public static int missingElement(int [] arr){
        int n = arr.length+1;
        int idx = -1;
        int totalSum = (n*(n+1))/2;
        int sum  =0;
        for (int j : arr) {
            if (j == 0)
            {
                idx = j;
            }
            else
            {
                sum += j;
            }
        }
        return totalSum-sum;
    }


    //another approaches
//    -------------------------------------------------------------
    public static void missingElement2( int arr[]){
        int n = arr.length+1;
        int xor =0;
        for(int i =0 ;i < arr.length ; i++){
            xor ^=arr[i];
            xor ^=(i+1);
        }
        System.out.println(xor^n);
    }
}

