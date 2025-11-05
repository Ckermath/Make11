import java.io.*;
import java.util.ArrayList;

public class HighScoreTable {
    private ArrayList<String> playerNames;
    private ArrayList<Integer> scores;
    public HighScoreTable() {
        this.playerNames = new ArrayList<>();
        this.scores = new ArrayList<>();
    }

    public void addScore(String playerName, int totalScore) {
        if (playerNames.size() < 5) {
            playerNames.add(playerName);
            scores.add(totalScore);
        } else {
            int lowestScoreIndex = findLowestScoreIndex(); // Find the index of the lowest score in the current high score table

            if (totalScore > scores.get(lowestScoreIndex)) { // If the new score is higher than the lowest score, replace the entry
                playerNames.set(lowestScoreIndex, playerName);
                scores.set(lowestScoreIndex, totalScore);
            }
        }
    }

    public void saveToFile(String fileName) { //Method that writes highscores to a text file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 0; i < playerNames.size(); i++) {
                writer.write(playerNames.get(i) + "," + scores.get(i));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile(String fileName) {
        playerNames.clear(); // Clears the Arraylists before new data is added
        scores.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    playerNames.add(parts[0]);
                    scores.add(Integer.parseInt(parts[1]));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private int findLowestScoreIndex() { // Method that iterates through an ArrayList of scores and compares them to find the index of the lowest score
        int lowestScore = scores.get(0);
        int lowestScoreIndex = 0;

        for (int i = 1; i < scores.size(); i++) {
            if (scores.get(i) < lowestScore)
            {
                lowestScore = scores.get(i);
                lowestScoreIndex = i;
            }
        }
        return lowestScoreIndex;
    }

    public void printScores() {
        System.out.println("High Scores:");
        for (int i = 0; i < playerNames.size(); i++) {
            System.out.println(playerNames.get(i) + ": " + scores.get(i));
        }
        System.out.println("-------------------------");
    }

    public boolean isHighScore(int totalScore) {
        if (playerNames.size() < 5) {
            return true; // If the high score table is not full, any new score is a high score
        } else {
            int lowestScore = scores.get(findLowestScoreIndex()); // Find the lowest score in the current high score table
            return totalScore > lowestScore; // Check if the new score is higher than the lowest score
        }
    }
    public void sortScores() { // Method that sorts scores and player names in descending order
        for (int i = 0; i < scores.size() - 1; i++) {
            for (int j = i + 1; j < scores.size(); j++) {
                if (scores.get(i) < scores.get(j))
                {  // Swap scores
                    int tempScore = scores.get(i);
                    scores.set(i, scores.get(j));
                    scores.set(j, tempScore);

                    //Swap Player Names
                    String tempName = playerNames.get(i);
                    playerNames.set(i, playerNames.get(j));
                    playerNames.set(j, tempName);
                }
            }
        }
    }
}