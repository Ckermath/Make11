import org.junit.Test;
import java.util.ArrayList;

import static org.junit.Assert.assertEquals;

    public class RoundTest {

        @Test
        public void testRoundToString() {
            // Create a sample Round
            ArrayList<Card> playerHand = new ArrayList<>();
            playerHand.add(new Card("Hearts", "3"));
            playerHand.add(new Card("Diamonds", "8"));
            playerHand.add(new Card("Hearts", "6"));
            playerHand.add(new Card("Clubs", "8"));
            playerHand.add(new Card("Spades", "4"));
            Card computerCard = new Card("Clubs", "7");
            Card selectedCard = new Card("Spades", "4");
            String outcome = "The user made 11! Point scored";
            Round round = new Round(playerHand, computerCard, selectedCard, outcome);

            // Define the expected output
            String expectedOutput = "Player's Hand: [3 of Hearts, 8 of Diamonds, 6 of Hearts, 8 of Clubs, 4 of Spades]\n" + "Computer's Card: 7 of Clubs\n" + "Card Played by Player: 4 of Spades\n" +
                    "Outcome: The user made 11! Point scored\n";

            // Test the toString method
            assertEquals(expectedOutput, round.toString());
        }

        @Test
        public void testGetOutcome() {
            // Create a sample Round
            ArrayList<Card> playerHand = new ArrayList<>();
            Card computerCard = new Card("Spades", "5");
            Card selectedCard = new Card("Hearts", "6");
            String outcome = "The user made 11! Point scored";
            Round round = new Round(playerHand, computerCard, selectedCard, outcome);

            // Test the getOutcome method
            assertEquals(outcome, round.getOutcome());
        }
    }