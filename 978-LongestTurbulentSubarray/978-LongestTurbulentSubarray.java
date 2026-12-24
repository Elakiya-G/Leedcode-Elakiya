// Last updated: 12/24/2026, 9:52:53 AM
class Solution {
    public int maxTurbulenceSize(int[] arr) {

        int n = arr.length;

        if (n == 1) {
            return 1;
        }

        int left = 0;
        int right = 1;
        int answer = 1;

        while (right < n) {

            // Two equal elements
            if (arr[right] == arr[right - 1]) {
                left = right;
            }

            // Only two elements
            else if (right - left == 1) {
                answer = Math.max(answer, 2);
            }

            // Direction is alternating
            else if ((arr[right] > arr[right - 1] && arr[right - 1] < arr[right - 2]) ||
                     (arr[right] < arr[right - 1] && arr[right - 1] > arr[right - 2])) {

                answer = Math.max(answer, right - left + 1);
            }

            // Direction did not alternate
            else {
                left = right - 1;
            }

            right++;
        }

        return answer;
    }
}