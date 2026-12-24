// Last updated: 12/24/2026, 9:49:29 AM
class Solution {
    public int minimumPushes(String word) {
        int[] count = new int[26];

        // Count frequency
        for (int i = 0; i < word.length(); i++) {
            count[word.charAt(i) - 'a']++;
        }

        // Sort frequencies
        java.util.Arrays.sort(count);

        int pushes = 0;
        int press = 1;
        int characters = 0;

        // Start from highest frequency
        for (int i = 25; i >= 0; i--) {
            if (count[i] == 0) {
                continue;
            }

            pushes = pushes + count[i] * press;
            characters++;

            // Every 8 characters, next push level
            if (characters == 8) {
                characters = 0;
                press++;
            }
        }

        return pushes;
    }
}