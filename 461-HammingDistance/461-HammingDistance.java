// Last updated: 12/24/2026, 9:55:33 AM
class Solution {
    public int hammingDistance(int x, int y) {
        int xor = x ^ y;
        int count = 0;

        while (xor != 0) {
            count += xor & 1;
            xor = xor >>> 1;
        }

        return count;
    }
}