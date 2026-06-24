package NeetCode_Blind_150_Questions;

import java.util.Arrays;

public class Contains_Duplicate {

    public static void main(String[] args){

        System.out.println(hasDuplicate(new int[] {1,2,3,1,2,3}));
    }


    public static boolean  hasDuplicate(int [] num){
        Arrays.sort(num);
        int index =0;
        int length = num.length;
        while(index < length-1 ){
            if(num[index] == num[index+1]){
                return true;
            }
            index++;
        }
        return false;
    }
}
