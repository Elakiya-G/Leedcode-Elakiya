// Last updated: 12/24/2026, 9:54:35 AM
import java.util.*;

class Solution {
    public String countOfAtoms(String formula) {
        Stack<Map<String, Integer>> stack = new Stack<>();
        stack.push(new HashMap<>());

        int i = 0;

        while (i < formula.length()) {
            char ch = formula.charAt(i);

            if (ch == '(') {
                stack.push(new HashMap<>());
                i++;
            } 
            else if (ch == ')') {
                Map<String, Integer> current = stack.pop();
                i++;

                int num = 0;
                while (i < formula.length() && Character.isDigit(formula.charAt(i))) {
                    num = num * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (num == 0) {
                    num = 1;
                }

                for (String atom : current.keySet()) {
                    current.put(atom, current.get(atom) * num);
                }

                Map<String, Integer> top = stack.peek();

                for (String atom : current.keySet()) {
                    top.put(atom, top.getOrDefault(atom, 0) + current.get(atom));
                }
            } 
            else {
                // Read atom name
                StringBuilder atom = new StringBuilder();
                atom.append(ch);
                i++;

                while (i < formula.length() && Character.isLowerCase(formula.charAt(i))) {
                    atom.append(formula.charAt(i));
                    i++;
                }

                // Read number
                int num = 0;
                while (i < formula.length() && Character.isDigit(formula.charAt(i))) {
                    num = num * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (num == 0) {
                    num = 1;
                }

                Map<String, Integer> top = stack.peek();
                top.put(atom.toString(),
                        top.getOrDefault(atom.toString(), 0) + num);
            }
        }

        Map<String, Integer> result = stack.pop();

        // Sort atoms alphabetically
        TreeMap<String, Integer> sorted = new TreeMap<>(result);

        StringBuilder answer = new StringBuilder();

        for (String atom : sorted.keySet()) {
            answer.append(atom);

            if (sorted.get(atom) > 1) {
                answer.append(sorted.get(atom));
            }
        }

        return answer.toString();
    }
}