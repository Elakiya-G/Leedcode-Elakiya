// Last updated: 12/24/2026, 9:54:19 AM
class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int a = 0;
        int b = 0;

        for (int i = 2; i <= n; i++) {
            int current = Math.min(
                b + cost[i - 1],
                a + cost[i - 2]
            );

            a = b;
            b = current;
        }

        return b;
    }
}