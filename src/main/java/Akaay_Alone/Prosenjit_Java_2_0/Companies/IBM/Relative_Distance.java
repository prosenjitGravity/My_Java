package Akaay_Alone.Prosenjit_Java_2_0.Companies.IBM;

import java.util.Arrays;

public class Relative_Distance {
    public static void main(String[] args) {

        calculateDifferences(new int[]{2,4,3,5});
//        System.out.println(calculateDifferences(new int[]{1}));
    }
    public static int[] calculateDifferences(int[] input) {
        int[] differences = new int[input.length];

        // Handle the special case of the first element
        differences[0] = 0;

        // Calculate differences for remaining elements
        for (int i = 1; i < input.length; i++) {
            int current = input[i];
            int previous = input[i - 1];
            int difference = current - previous;

            // Store 0 for negative differences
            differences[i] = Math.max(difference, 0);
        }
        System.out.println("-----> "+ Arrays.toString(differences));

        return differences;
    }
}
