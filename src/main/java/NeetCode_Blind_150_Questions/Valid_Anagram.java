package NeetCode_Blind_150_Questions;

import java.util.Arrays;

public class Valid_Anagram {
    public static void main(String[] args) {
        System.out.println(isAnagram("racecar", "carrace"));
    }

    public  static boolean isAnagram(String s, String t){
        if(s.length() != t.length()){
            return false;
        }else{
            char[] sArray = s.toCharArray();
            char[] tArray = t.toCharArray();

            Arrays.sort(sArray);
            Arrays.sort(tArray);
            for( char ch =0 ; ch < sArray.length;ch++ ){
                System.out.println(sArray[ch] +""+ tArray[ch]);
                if(sArray[ch] != tArray[ch]){
                    return false;
                }
            }
            return true;
        }

    }
}
