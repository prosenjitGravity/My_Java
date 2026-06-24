package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;


import java.util.HashMap;

/*
*
Code
Testcase
Test Result
Test Result
205. Isomorphic Strings
Easy
Topics
Companies
Given two strings s and t, determine if they are isomorphic.

Two strings s and t are isomorphic if the characters in s can be replaced to get t.

All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.



Example 1:

Input: s = "egg", t = "add"
Output: true
Example 2:

Input: s = "foo", t = "bar"
Output: false
Example 3:

Input: s = "paper", t = "title"
Output: true
 */
public class Isomorphic_String {
    public static void main(String[] args){
        System.out.println(isIsomorphic("paper","title"));
    }
    static public boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character,Character> mp1 = new HashMap<>();
        HashMap<Character,Boolean> mp2 = new HashMap<>();
        for(int i=0; i<s.length();i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if(mp1.containsKey(ch1) == true){
                if(mp1.get(ch1)!= ch2){
                    return false;
                }
            }else {
                if(mp2.containsKey(ch2)== true){
                    return false;
                }else{
                    mp1.put(ch1,ch2);
                    mp2.put(ch2,true);
                }
            }
        }
        return true;
    }

}
