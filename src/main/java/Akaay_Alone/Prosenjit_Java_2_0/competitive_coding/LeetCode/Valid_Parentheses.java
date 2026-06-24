package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;

import java.util.HashMap;
import java.util.Stack;

/*
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.


Example 1:

Input: s = "()"
Output: true
Example 2:

Input: s = "()[]{}"
Output: true
Example 3:

Input: s = "(]"
Output: false
* */
public class Valid_Parentheses {
    public static void main(String[] args) {
        System.out.println("output " + isValid("(){}"));
        System.out.println("output " + isValid2("(])"));

    }

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[') {
                stack.push(s.charAt(i));
            } else if (s.charAt(i) == ')') {
                if (stack.isEmpty() || stack.pop() != '(') {
                    System.out.println("stack 1 == " + stack);
                    return false;
                }
            } else if (s.charAt(i) == '}') {
                if (stack.isEmpty() || stack.pop() != '{') {
                    return false;
                }
            } else if (s.charAt(i) ==']') {
                if (stack.isEmpty() || stack.pop() != '['){
                    return false;
                }
            }
        }
        System.out.println("stack--->" + stack);
        return stack.isEmpty();
    }

// process 2
    public static boolean isValid2(String s) {
        char[] arr = new char[s.length()];
        int index =-1;
        for(char ch : s.toCharArray()){
            if(ch =='(' || ch =='{' || ch =='['){
                arr[++index]=ch;
            }else {
                if (index == -1) {
                    return false;
                }
                if (ch == ')' && arr[index] == '(' || ch == '}' && arr[index] == '{' || ch == ']' && arr[index] == '[') {
                    index--;
                }else{
                    return false;
                }
            }
        }
        return index == -1 ;
    }
}
