// Last updated: 12/24/2026, 9:57:13 AM
class Solution {
    public int hammingWeight(int n) {
        int count = 0;

        while (n != 0) {
            count += n & 1;
            n = n >>> 1;
        }

        return count;
    }
}