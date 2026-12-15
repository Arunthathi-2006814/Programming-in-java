import java.util.Arrays;
import java.util.Comparator;

public class Arrays2 {

    public static void rankPlayers(String[] players, int[] scores) {

        Integer[] indexes = new Integer[players.length];

        // Store indexes
        for (int i = 0; i < players.length; i++) {
            indexes[i] = i;
        }

        // Sort using Comparator
        Arrays.sort(indexes, new Comparator<Integer>() {

            public int compare(Integer i, Integer j) {

                // Descending score
                if (scores[i] != scores[j]) {
                    return Integer.compare(scores[j], scores[i]);
                }

                // Alphabetical order ignoring case
                return players[i].compareToIgnoreCase(players[j]);
            }
        });

        // Print sorted leaderboard
        for (int i : indexes) {
            System.out.println(players[i] + " " + scores[i]);
        }
    }

    public static void main(String[] args) {

        String[] players = {"Arun", "bala", "Charlie", "deepak"};

        int[] scores = {90, 95, 90, 95};

        rankPlayers(players, scores);
    }
}