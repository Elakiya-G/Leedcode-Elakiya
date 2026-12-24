// Last updated: 12/24/2026, 9:55:53 AM
class Solution {
    public int splitArray(int[] nums, int k) {

        long left = 0;
        long right = 0;

        // Find the minimum and maximum possible answer
        for (int num : nums) {
            left = Math.max(left, num);
            right = right + num;
        }

        // Binary Search
        while (left < right) {

            long mid = left + (right - left) / 2;

            int parts = 1;
            long sum = 0;

            for (int num : nums) {

                if (sum + num > mid) {
                    parts++;
                    sum = num;
                } else {
                    sum = sum + num;
                }
            }

            if (parts <= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }
}