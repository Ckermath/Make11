import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Deck {
    private static List<Card> cards;
    public Deck(){
        cards = new ArrayList<>();
        createDeck();
    }

    private void createDeck(){

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Queen", "King", "Jack", "Ace"};
        for (String suit : suits){
            for (String rank : ranks) {
                cards.add(new Card(suit, rank));
            }
        }
    }
    public void shuffle(){
        Collections.shuffle(cards);
    }

    public List<Card> deal(int numCards){
        List<Card> cardDealt = new ArrayList<>();
        for (int i = 0; i < numCards && !isEmpty(); i++){
            cardDealt.add(cards.remove(0)); //
        }
        return cardDealt; // Returns a list of cards that have been dealt
    }

    public boolean isEmpty() { // Boolean method that checks if there are any cards left in the deck
        return cards.isEmpty();
    }
}
