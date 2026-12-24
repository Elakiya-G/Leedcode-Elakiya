// Last updated: 12/24/2026, 9:52:11 AM
import java.util.*;

class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {

        HashMap<Integer, Integer> losses = new HashMap<>();

        // Count losses of each player
        for (int i = 0; i < matches.length; i++) {

            int winner = matches[i][0];
            int loser = matches[i][1];

            // Add winner with 0 losses if not present
            if (!losses.containsKey(winner)) {
                losses.put(winner, 0);
            }

            // Increase loser's loss count
            losses.put(loser, losses.getOrDefault(loser, 0) + 1);
        }

        List<Integer> zeroLoss = new ArrayList<>();
        List<Integer> oneLoss = new ArrayList<>();

        // Separate players based on losses
        for (int player : losses.keySet()) {

            if (losses.get(player) == 0) {
                zeroLoss.add(player);
            }
            else if (losses.get(player) == 1) {
                oneLoss.add(player);
            }
        }

        // Sort both lists
        Collections.sort(zeroLoss);
        Collections.sort(oneLoss);

        List<List<Integer>> answer = new ArrayList<>();

        answer.add(zeroLoss);
        answer.add(oneLoss);

        return answer;
    }
}