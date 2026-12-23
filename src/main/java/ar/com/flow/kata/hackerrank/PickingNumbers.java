package ar.com.flow.kata.hackerrank;

import java.util.List;

/**
 * Given an array of integers, find the longest subarray where the absolute difference between any two elements is less than or equal to.
 * https://www.hackerrank.com/challenges/picking-numbers/problem
 */
public class PickingNumbers {
    public static int longestSubarray(List<Integer> a) {
        List<Integer> sortedList = a.stream().sorted().toList();
        int left = 0;
        int maxLength = 0;

        for (int right = left; right < sortedList.size(); right++) {
            while (Math.abs(sortedList.get(right) - sortedList.get(left)) > 1) {
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
