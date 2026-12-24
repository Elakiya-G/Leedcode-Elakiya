// Last updated: 12/24/2026, 9:55:08 AM
import java.util.*;

class Solution {
    public boolean isValid(String code) {
        Stack<String> stack = new Stack<>();
        int i = 0;
        int n = code.length();

        while (i < n) {

            // CDATA
            if (code.startsWith("<![CDATA[", i)) {
                if (stack.isEmpty()) {
                    return false;
                }

                int end = code.indexOf("]]>", i + 9);

                if (end == -1) {
                    return false;
                }

                i = end + 3;
            }

            // Closing tag
            else if (code.startsWith("</", i)) {
                int end = code.indexOf('>', i + 2);

                if (end == -1) {
                    return false;
                }

                String tag = code.substring(i + 2, end);

                if (!isValidTag(tag)) {
                    return false;
                }

                if (stack.isEmpty() || !stack.pop().equals(tag)) {
                    return false;
                }

                i = end + 1;
            }

            // Opening tag
            else if (code.charAt(i) == '<') {

                // If there is no parent tag, this can only be
                // the first and only root tag.
                if (stack.isEmpty() && i != 0) {
                    return false;
                }

                int end = code.indexOf('>', i + 1);

                if (end == -1) {
                    return false;
                }

                String tag = code.substring(i + 1, end);

                if (!isValidTag(tag)) {
                    return false;
                }

                stack.push(tag);
                i = end + 1;
            }

            // Normal text
            else {
                if (stack.isEmpty()) {
                    return false;
                }

                i++;
            }
        }

        return stack.isEmpty();
    }

    private boolean isValidTag(String tag) {
        if (tag.length() < 1 || tag.length() > 9) {
            return false;
        }

        for (char c : tag.toCharArray()) {
            if (c < 'A' || c > 'Z') {
                return false;
            }
        }

        return true;
    }
}