// Last updated: 12/24/2026, 9:55:13 AM
import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Sum 0 occurs once
        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];

            // Check whether sum - k exists
            if (map.containsKey(sum - k)) {
                count = count + map.get(sum - k);
            }

            // Store current prefix sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}