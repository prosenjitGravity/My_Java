package Practice_In_2025.Mathematics;

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Arrays;
/* Test Cases and explanation
  8640−0468  =8172
  8721−1278  =7443
  7443−3447  =3996
  9963−3699  =6264
  6642−2466  =4176
  7641−1467  =6174.
*/
public class KaprekarNumber_Constant {
    static BufferedReader predator = new BufferedReader(new InputStreamReader(System.in));
    static int result = 0;
    static int iterationCount =0 ;

    public static int[] convertingToSum(int value){
        int nums[] = new int[4];
        for(int i =0;i<nums.length;i++){
            nums[i] = value % 10;
            value/=10;
        }
        return nums;
    }

    public static int ascending(int value[]){
        int sum = 0;
        Arrays.sort(value);
        for (int i=0;i< value.length;i++){
            sum= (sum * 10 )+ value[i];
        }
        return sum;
    }
    public static int descending(int value[]){
        int sum = 0;
        Arrays.sort(value);
        for (int i=value.length-1;i>=0 ;i--){
            sum= (sum * 10 )+ value[i];
        }
        return sum;
    }
    public static int isItKaprekarConatant(int number){
        while(result != 6174){
            iterationCount++;
            result = (descending(convertingToSum(number)) - ascending(convertingToSum(number)));
            System.out.println(descending(convertingToSum(number)) + " - " + ascending(convertingToSum(number)) + " result is : " + result);
            isItKaprekarConatant(result);
        }
        return result;
    }

    public static void main(String[] prosenjit)throws IOException{
        System.out.println("Enter the Number : ");
        int num = Integer.parseInt(predator.readLine());

        System.out.println("converting in array is  : "+ Arrays.toString(KaprekarNumber_Constant.convertingToSum(num)));
        System.out.println(KaprekarNumber_Constant.ascending(convertingToSum(num)));
        System.out.println(KaprekarNumber_Constant.descending(convertingToSum(num)));

        System.out.println("the result is : "+ isItKaprekarConatant(num));
        System.out.println("number of iteration is  : "+iterationCount);


    }
}
