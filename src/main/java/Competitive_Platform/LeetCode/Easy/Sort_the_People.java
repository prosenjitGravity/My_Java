package Competitive_Platform.LeetCode.Easy;
/*
2418. Sort the People

* You are given an array of strings names, and an array heights that consists of distinct positive integers. Both arrays are of length n.

For each index i, names[i] and heights[i] denote the name and height of the ith person.

Return names sorted in descending order by the people's heights.



Example 1:

Input: names = ["Mary","John","Emma"], heights = [180,165,170]
Output: ["Mary","Emma","John"]
Explanation: Mary is the tallest, followed by Emma and John.
Example 2:

Input: names = ["Alice","Bob","Bob"], heights = [155,185,150]
Output: ["Bob","Alice","Bob"]
Explanation: The first Bob is the tallest, followed by Alice and the second Bob.*/

import java.util.*;
import java.util.stream.Collectors;

public class Sort_the_People {

    public static void main(String[] args){
        sortPeople(new String[]{"Alice","Bob","Bob"}, new int[]{155,185,150});
    }


    public static String[] sortPeople(String[] names, int[] heights) {
        if(names.length == heights.length) {
            HashMap<Integer,String > hashMap = new HashMap<>();
            for (int i = 0; i < names.length; i++) {
                hashMap.put(heights[i],names[i]);
            }
            System.out.println("hashMap is  : " +Arrays.asList(sortHashMapValuesDescending( hashMap)));
            return sortHashMapValuesDescending(hashMap);

        }else{
            return new String[0];
        }
    }
    public static String[] sortHashMapValuesDescending(Map<Integer, String> map) {
        // Create a list of entries from the map.  This is necessary for sorting.
        List<Map.Entry<Integer, String>> entryList = new ArrayList<>(map.entrySet());

        // Sort the list of entries by the *value* (String) in descending order.
        entryList.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        // Extract the values (Strings) from the sorted list of entries and return them.
        return entryList.stream()
                .map(Map.Entry::getValue)
                .toArray(String[]::new);
    }
}
