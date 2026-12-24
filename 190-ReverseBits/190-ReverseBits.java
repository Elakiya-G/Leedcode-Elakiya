// Last updated: 12/24/2026, 9:57:15 AM
public class Solution {
    public int reverseBits(int n) {
        int result = 0;

        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1);
            n = n >>> 1;
        }

        return result;
    }
}