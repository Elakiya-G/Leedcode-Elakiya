// Last updated: 12/24/2026, 9:53:15 AM
class Solution {
    public int[] sortArrayByParityII(int[] nums) {

        int[] ans = new int[nums.length];

        int evenIndex = 0;
        int oddIndex = 1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] % 2 == 0) {
                ans[evenIndex] = nums[i];
                evenIndex += 2;
            } else {
                ans[oddIndex] = nums[i];
                oddIndex += 2;
            }
        }

        return ans;
    }
}