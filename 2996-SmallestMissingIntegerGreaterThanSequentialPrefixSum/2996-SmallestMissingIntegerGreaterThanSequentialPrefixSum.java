// Last updated: 12/24/2026, 9:49:52 AM
import java.util.HashSet;

class Solution {
    public int missingInteger(int[] nums) {

        int sum = nums[0];

        // Find the sequential prefix and its sum
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                sum += nums[i];
            } else {
                break;
            }
        }

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        while (set.contains(sum)) {
            sum++;
        }

        return sum;
    }
}