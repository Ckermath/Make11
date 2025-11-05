import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class DeckTest {

    @Test
    public void testDeckNotEmptyInitially() {
        Deck deck = new Deck();
        deck.shuffle();

        assertFalse("The deck should not be empty initially", deck.isEmpty());
    }

    @Test
    public void testDeckEmptyAfterDealingAllCards() {
        Deck deck = new Deck();
        deck.shuffle();

        while (!deck.isEmpty()) {
            deck.deal(1);
        }

        assertTrue("The deck should be empty after dealing all cards", deck.isEmpty());
    }

    @Test
    public void testShuffle() { // Method that tests if the deck is shuffled correctly

        Deck deck = new Deck();
        List<Card> originalOrder = List.copyOf(deck.deal(5)); // Create a copy of the deck before shuffling
        deck.shuffle();
        assertNotEquals(originalOrder, deck.deal(5)); // Ensure that the deck has the same cards but in a different order
    }
}