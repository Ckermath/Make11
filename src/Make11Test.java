import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

public class Make11Test{

    @Test
    public void testMake11() {
        // Test when the sum is 11
        Card card1 = new Card("Spades", "5");
        Card card2 = new Card("Clubs", "6");
        assertTrue(Make11.make11(card1, card2));

        // Test when the sum is not 11
        Card card3 = new Card("Diamonds", "7");
        assertFalse(Make11.make11(card1, card3));
    }

    @Test
    public void testHasPictureCard() {
        // Test when there is a picture card in the hand
        List<Card> playerHandWithPictureCard = new ArrayList<>();
        playerHandWithPictureCard.add(new Card("Diamonds", "Queen")); // Picture card
        playerHandWithPictureCard.add(new Card("Spades", "Ace"));

        assertTrue(Make11.hasPictureCard(playerHandWithPictureCard, playerHandWithPictureCard.get(1)));

        List<Card> playerHandWithoutPictureCard = new ArrayList<>();
        playerHandWithoutPictureCard.add(new Card("Hearts", "2"));
        assertFalse(Make11.hasPictureCard(playerHandWithoutPictureCard, playerHandWithoutPictureCard.get(0)));
    }
}
