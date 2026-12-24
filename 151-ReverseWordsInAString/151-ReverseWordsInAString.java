// Last updated: 12/24/2026, 9:57:37 AM
class Solution {
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");

        String result = "";

        for (int i = words.length - 1; i >= 0; i--) {
            result = result + words[i];

            if (i != 0) {
                result = result + " ";
            }
        }

        return result;
    }
}