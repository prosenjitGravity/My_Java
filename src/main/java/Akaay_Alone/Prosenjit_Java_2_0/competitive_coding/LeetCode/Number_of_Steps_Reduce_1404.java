package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;

public class Number_of_Steps_Reduce_1404 {
    public static void main(String[] args) {
        numSteps("1101");
    }

    static void numSteps(String s) {
        System.out.println("s : " + s.length());
        int num = Integer.parseInt(s);
        System.out.println("num : " + num);
        int decimal = binaryToDecimal(num);
        System.out.println("output : " + returnSteps(decimal,0));
    }

    static int binaryToDecimal(int binary) {
        int sum = 0;
        int power = 0;
        while (binary != 0) {
            int rem = binary % 10;
            sum += (rem * Math.pow(2, power++));
            binary /= 10;
        }
        System.out.println("the sum is  " + sum);
        return sum;
    }

    static int returnSteps(int number,int step) {
        System.out.println("original number : "+number);

       if(number==1){
           return step;
       }
       if(number%2==0){
           step++;
           returnSteps((number/2),step);
       }else{
           step++;
           returnSteps((number+1),step);
       }

        System.out.println("step :"+step);

        return step;
    }
}
