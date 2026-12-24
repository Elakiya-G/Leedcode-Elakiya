// Last updated: 12/24/2026, 10:00:08 AM
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int n = nums1.length;
        int m = nums2.length;

        int[] arr = new int[n + m];

        int i = 0, j = 0, k = 0;

        // Merge both sorted arrays
        while (i < n && j < m) {
            if (nums1[i] < nums2[j]) {
                arr[k] = nums1[i];
                i++;
            } else {
                arr[k] = nums2[j];
                j++;
            }
            k++;
        }

        // Remaining elements of nums1
        while (i < n) {
            arr[k] = nums1[i];
            i++;
            k++;
        }

        // Remaining elements of nums2
        while (j < m) {
            arr[k] = nums2[j];
            j++;
            k++;
        }

        int total = n + m;

        // Odd number of elements
        if (total % 2 == 1) {
            return arr[total / 2];
        }

        // Even number of elements
        return (arr[total / 2 - 1] + arr[total / 2]) / 2.0;
    }
}