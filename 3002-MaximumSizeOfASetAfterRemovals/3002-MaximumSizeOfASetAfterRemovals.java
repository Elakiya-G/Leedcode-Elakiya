// Last updated: 12/24/2026, 9:49:54 AM
import java.util.HashSet;

class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {

        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        // Store unique elements
        for (int x : nums1) {
            set1.add(x);
        }

        for (int x : nums2) {
            set2.add(x);
        }

        int n = nums1.length;

        // Elements present only in set1
        int only1 = 0;
        for (int x : set1) {
            if (!set2.contains(x)) {
                only1++;
            }
        }

        // Elements present only in set2
        int only2 = 0;
        for (int x : set2) {
            if (!set1.contains(x)) {
                only2++;
            }
        }

        // Common elements
        int common = 0;
        for (int x : set1) {
            if (set2.contains(x)) {
                common++;
            }
        }

        // We can take at most n/2 from each array
        int take1 = Math.min(only1, n / 2);
        int take2 = Math.min(only2, n / 2);

        // Remaining spaces can be filled using common elements
        int remaining = n - take1 - take2;

        int takeCommon = Math.min(common, remaining);

        return take1 + take2 + takeCommon;
    }
}