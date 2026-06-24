package Akaay_Alone.Prosenjit_Java_2_0.Companies.IBM;

public class TwoD_ti_OneD {
    public static void main(String[] args) {
        converter(getArray());
    }
    static void converter(int arr[][]){
        int newArr[] = new int[arr.length*arr.length];
        for (int i=0;i<arr.length;i++){
            int value =(i*arr[i].length +i);
            System.out.println(value);
        }
    }
    static int[][] getArray(){
        return new int[][] {{1,2,3},{4,5,6},{7,8,9}};
    }
}
