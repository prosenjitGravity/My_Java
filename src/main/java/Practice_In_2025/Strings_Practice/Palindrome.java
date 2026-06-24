package Practice_In_2025.Strings_Practice;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class Palindrome {
    public static BufferedReader predator  = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) throws IOException {
        System.out.println("Enter string : ");
        String data = predator.readLine();
        System.out.println("the "+data+" is"+(isPalindrome(data.toLowerCase().trim())?" Palindrome":" Not Palindrome"));

    }
    public static boolean isPalindrome(String str){
        int str_length =str.length()/2;
        int start =0 ;
        while(start!=str_length){
            if (str.charAt(start)!= str.charAt(str.length()-1-start)){
                return false;
            }
            start++;
        }
        return true;
    }
}
