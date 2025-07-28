package wiprojavaassign;

import java.util.*;

public class UniqueEvenSum {
    public static void main(String[] args) {
        int[] input = {2, 3, 54, 1, 6, 7, 7};

        // Use Set to remove duplicates
        Set<Integer> uniqueSet = new HashSet<>();
        for (int num : input) {
            uniqueSet.add(num);
        }

        // Calculate sum of even numbers
        int sum = 0;
        for (int num : uniqueSet) {
            if (num % 2 == 0) {
                sum += num;
            }
        }

        System.out.println("Sum of even numbers (after removing duplicates): " + sum);
    }
}
