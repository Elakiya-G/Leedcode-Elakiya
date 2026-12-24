// Last updated: 12/24/2026, 9:50:31 AM
class Solution {
    public int minimumMoves(String s) {
        int count = 0;
        int i = 0;

        while (i < s.length()) {
            if (s.charAt(i) == 'X') {
                count++;
                i += 3;   // Convert this and the next two characters
            } else {
                i++;
            }
        }

        return count;
    }
}