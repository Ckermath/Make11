import java.util.ArrayList;

public class Replay {
    private ArrayList<Round> savedRound;

    public Replay()
    {
        this.savedRound = new ArrayList<>();
    } // Create a new Array List savedRound

    public void addRoundSave(Round saveCurrentRound)
    {
        savedRound.add(saveCurrentRound); // Add the current round to the savedRound Array List
    }

    public void displayReplay() { // Method that iterates through the Array List of saved rounds and outputs information about each round
        for (int i = 0; i < savedRound.size(); i++) {
            System.out.println("Round " + (i + 1) + ":\n" + savedRound.get(i));
        }
    }
}