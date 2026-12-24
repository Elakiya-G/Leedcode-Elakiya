// Last updated: 12/24/2026, 9:56:44 AM
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        // Product of elements before i
        int product = 1;
        for (int i = 0; i < n; i++) {
            ans[i] = product;
            product = product * nums[i];
        }

        // Product of elements after i
        product = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] = ans[i] * product;
            product = product * nums[i];
        }

        return ans;
    }
}