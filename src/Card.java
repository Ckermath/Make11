import java.util.Arrays;
import java.util.List;

public class Card {
    private String suit;
    private String rank;

    public Card(String suit, String rank){
        this.rank = rank;
        this.suit = suit;
    }

    public String getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

    public int getValue(){
        if (rank.equals("Jack") || rank.equals("Queen") || rank.equals("King")){ //Sets the values for the picture cards
            return 10;
        } else if (rank.equals("Ace")) {
            return 1;
        } else {
            return Integer.parseInt(rank); //For numeric cards (2 to 10)
        }
    }

    public boolean sameSuit(Card secondCard){
        return this.suit.equals(secondCard.suit);
    }


    public String toString(){
        return rank + " of " + suit;
    }

    public boolean isPictureCard() {
        List<String> pictureCards = Arrays.asList("Jack", "Queen", "King");
        return pictureCards.contains(rank); // Checks if the rank of the card is Jack, King or Queen
    }
}
