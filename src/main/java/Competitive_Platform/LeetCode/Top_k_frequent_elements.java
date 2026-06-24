package Competitive_Platform.LeetCode;

import java.util.*;

public class Top_k_frequent_elements {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(topKFrequent(new int[]{1, 1, 1, 1, 2, 2, 3, 3, 4}, 2)));
    }


    public static int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] bucket = new List[nums.length + 1];
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int n : nums) {
            frequencyMap.put(n, frequencyMap.getOrDefault(n, 0) + 1);
        }
        for (int key : frequencyMap.keySet()) {
            if (bucket[frequencyMap.get(key)] == null) {
                bucket[frequencyMap.get(key)] = new ArrayList<>();
            }
            bucket[frequencyMap.get(key)].add(key);
        }

        int[] finalRes = new int[k];
        int count = 0;

        for (int i = bucket.length - 1; (i >=0 && count < k); i--) {
            if (bucket[i] != null) {
                for (Integer integer : bucket[i]) {
                    if(count<k) {
                        finalRes[count++] = integer;
                    }else{
                        break;
                    }

                }
            }
        }
        return finalRes;
    }
}
