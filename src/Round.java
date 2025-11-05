import java.util.ArrayList;

public class Round {
        private ArrayList<Card> playerHand;
        private Card computerCard;
        private Card selectedCard;
        private String outcome;

        public Round(ArrayList<Card> playerHand, Card computerCard, Card cardPlayedByPlayer, String outcome) {
            this.playerHand = new ArrayList<>(playerHand);
            this.computerCard = computerCard;
            this.selectedCard = cardPlayedByPlayer;
            this.outcome = outcome;
        }

    public String getOutcome() {
        return outcome;
    }

        public String toString() {
            return "Player's Hand: " + playerHand +
                    "\nComputer's Card: " + computerCard +
                    "\nCard Played by Player: " + selectedCard +
                    "\nOutcome: " + outcome + "\n";
        }
    }
