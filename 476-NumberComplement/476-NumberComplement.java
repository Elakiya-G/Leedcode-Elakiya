// Last updated: 12/24/2026, 9:55:27 AM
class Solution {
    public int findComplement(int num) {
        int mask = 0;
        int temp = num;

        while (temp != 0) {
            mask = (mask << 1) | 1;
            temp = temp >> 1;
        }

        return num ^ mask;
    }
}