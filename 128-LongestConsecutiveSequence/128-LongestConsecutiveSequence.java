// Last updated: 12/24/2026, 9:58:04 AM
import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Store all numbers
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int longest = 0;

        // Loop through unique numbers
        for (int num : set) {

            // Only start from the first number
            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                // Find consecutive numbers
                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}