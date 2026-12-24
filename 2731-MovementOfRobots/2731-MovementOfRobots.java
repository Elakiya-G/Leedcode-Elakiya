// Last updated: 12/24/2026, 9:50:10 AM
import java.util.*;

class Solution {
    public int sumDistance(int[] nums, String s, int d) {
        int n = nums.length;
        long[] pos = new long[n];

        // Find final positions
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'R') {
                pos[i] = (long) nums[i] + d;
            } else {
                pos[i] = (long) nums[i] - d;
            }
        }

        // Sort positions
        Arrays.sort(pos);

        long result = 0;
        long prefix = 0;
        long mod = 1000000007;

        // Calculate sum of distances
        for (int i = 0; i < n; i++) {
            result = (result + pos[i] * i - prefix) % mod;
            prefix = (prefix + pos[i]) % mod;
        }

        return (int) result;
    }
}