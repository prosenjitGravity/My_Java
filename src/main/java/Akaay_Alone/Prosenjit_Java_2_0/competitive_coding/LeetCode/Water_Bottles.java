package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;

public class Water_Bottles {
    public static void main(String[] args){
//        System.out.println(numWaterBottles(15,4));
        numWaterBottles(15,4);
    }
    public static int numWaterBottles(int numBottles, int numExchange) {
//        return recursion(numBottles,numExchange,0);
        int sum =numBottles;
        while(numBottles >=numExchange){
            int newBottles = numBottles/numExchange;
            int rem = numBottles % numExchange;
            sum+= newBottles;
            numBottles = newBottles + rem;
        }
        return sum;
    }
    private static int recursion(int a, int b,int c){
        if(a==0){
            return c;
        }
        c=c+a;
        return recursion(a/b,b,c);
    }

}
