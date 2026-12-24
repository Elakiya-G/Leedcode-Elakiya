// Last updated: 12/24/2026, 10:00:04 AM
class Solution {
    public String convert(String s, int numRows) {

        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        String result = "";

        for (int row = 0; row < numRows; row++) {

            int index = row;
            boolean down = true;

            while (index < s.length()) {

                result = result + s.charAt(index);

                if (row == 0 || row == numRows - 1) {
                    index = index + 2 * (numRows - 1);
                } else {
                    if (down) {
                        index = index + 2 * (numRows - row - 1);
                    } else {
                        index = index + 2 * row;
                    }

                    down = !down;
                }
            }
        }

        return result;
    }
}