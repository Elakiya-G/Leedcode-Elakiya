// Last updated: 12/24/2026, 9:50:14 AM
class Solution {
    public int findTheLongestBalancedSubstring(String s) {
        int i = 0;
        int max = 0;
        int n = s.length();

        while (i < n) {
            int zero = 0;
            int one = 0;

            while (i < n && s.charAt(i) == '0') {
                zero++;
                i++;
            }

            while (i < n && s.charAt(i) == '1') {
                one++;
                i++;
            }

            max = Math.max(max, 2 * Math.min(zero, one));
        }

        return max;
    }
}