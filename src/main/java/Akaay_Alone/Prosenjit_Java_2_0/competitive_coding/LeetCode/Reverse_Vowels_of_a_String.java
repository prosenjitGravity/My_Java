package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;

public class Reverse_Vowels_of_a_String {
    public static void main(String[] args) {
        System.out.println(reverseVowels("hello"));
    }
    public static String reverseVowels(String s) {
        String vowels ="";
        String prepareString="";
        for (int i=s.length()-1;i>=0;i--){
            if(s.charAt(i) =='A'|| s.charAt(i) =='a'||s.charAt(i) =='E'||s.charAt(i) =='e'||s.charAt(i) =='I'||s.charAt(i) =='i'||s.charAt(i) =='O'||s.charAt(i) =='o'||s.charAt(i) =='U'||s.charAt(i) =='u'){
                vowels+=s.charAt(i);
            }
        }
        int index =0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) =='A'|| s.charAt(i) =='a'||s.charAt(i) =='E'||s.charAt(i) =='e'||s.charAt(i) =='I'||s.charAt(i) =='i'||s.charAt(i) =='O'||s.charAt(i) =='o'||s.charAt(i) =='U'||s.charAt(i) =='u'){
                prepareString +=vowels.charAt(index++);
            }else{
                prepareString+=s.charAt(i);
            }
        }
        return prepareString ;
    }
}
