package Akaay_Alone.Prosenjit_Java_2_0.Companies.IBM;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ContainsCommonSubString {
    static BufferedReader predator= new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args){
        commonSubString(List.of(new String[]{"hello", "hi"}),List.of(new String[]{"world","bye"}));
    }
    static void commonSubString(List<String> a, List<String> b){
        if (a.size()!=b.size()){
            throw new IllegalArgumentException("List must be of the same length");
        }
        for (int i=0;i<a.size();i++){
            boolean hasCommon = hasCommonSubstring(a.get(i),b.get(i));
            if (hasCommon){
                System.out.println("Yes");
            }else {
                System.out.println("No");
            }
        }
    }
    private static boolean hasCommonSubstring(String s1, String s2){
        Set<String> substrings = new HashSet<>();
        for(int i=0;i<s1.length();i++){
            for (int j=i+1;j<=s1.length();j++){
                substrings.add(s1.substring(i,j));
            }
        }
        for (int i=0;i<s2.length();i++){
            for (int j=i+1;j<s2.length();j++){
                if(substrings.contains(s2.substring(i,j))){
                    return true;
                }
            }
        }
        return false;
    }
}
