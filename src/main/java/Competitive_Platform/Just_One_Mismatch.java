package Competitive_Platform;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Just_One_Mismatch {
    public static void main(String[] args) {
        System.out.println(isStringExist2(new String[]{"bana", "apple", "banaba", "bonanzo"}, 4, "banana"));
    }

    static boolean isStringExist(String arr[], int N, String S) {
        // code here approa
//        String[] newArray = recognizeData(arr,S);
//        for (String s :newArray){
//            if(s.equals(S)) {
//                return true;
//            }
//        }
        return false;
    }

    private static String[] recognizeData(String[] arr, String target) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (String s : arr) {
            if (s.length() == target.length()) {
                char[] chars = s.toCharArray();   // convert to char array
                Arrays.sort(chars);               // sort characters
                String sortedString = new String(chars);
                arrayList.add(sortedString);
            }
        }
        return arrayList.toArray(new String[0]);
    }

    static boolean isStringExist2(String arr[], int N, String S) {
        for (String str : arr) {
            if (str.length() != S.length()) {
                continue;
            }

            int mismatchCount = 0;

            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) != S.charAt(i)) {
                    mismatchCount++;
                }
                if (mismatchCount > 1) {
                    break;
                }
            }
            if (mismatchCount == 1) {

                return true;
            }
        }
        return false;
    }


}
