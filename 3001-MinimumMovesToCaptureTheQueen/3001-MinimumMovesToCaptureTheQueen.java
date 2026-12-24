// Last updated: 12/24/2026, 9:49:34 AM
class Solution {
    public int minMovesToCaptureTheQueen(int a, int b, int c, int d, int e, int f) {

        // Rook captures queen in 1 move
        if (a == e) {
            // Bishop is not between them
            if (!(c == a && d > Math.min(b, f) && d < Math.max(b, f))) {
                return 1;
            }
        }

        if (b == f) {
            // Bishop is not between them
            if (!(d == b && c > Math.min(a, e) && c < Math.max(a, e))) {
                return 1;
            }
        }

        // Bishop captures queen in 1 move
        if (Math.abs(c - e) == Math.abs(d - f)) {

            // Rook is NOT on the same diagonal between bishop and queen
            if (!(Math.abs(a - c) == Math.abs(b - d) &&
                  a > Math.min(c, e) &&
                  a < Math.max(c, e))) {
                return 1;
            }

            if (!(Math.abs(a - c) == Math.abs(b - d) &&
                  b > Math.min(d, f) &&
                  b < Math.max(d, f))) {
                return 1;
            }
        }

        return 2;
    }
}