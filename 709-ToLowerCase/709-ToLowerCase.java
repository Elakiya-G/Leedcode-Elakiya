// Last updated: 12/24/2026, 9:54:28 AM
class Solution {
    public String toLowerCase(String s) {
        StringBuilder result = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                result.append((char)(ch + ('a' - 'A')));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}