// Last updated: 12/24/2026, 9:51:57 AM
class Solution {
    public int removePalindromeSub(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return 2;
            }
            i++;
            j--;
        }

        return s.length() == 0 ? 0 : 1;
    }
}