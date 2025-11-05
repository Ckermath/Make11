import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Make11 {
    public static void main(String[] args) {
        int totalScore = 0;
        int roundNum = 1;
        String outcome = "";
        String playerName = "";

        Deck deck = new Deck();
        deck.shuffle();
        Scanner scanner = new Scanner(System.in);
        HighScoreTable highScoreTable = new HighScoreTable();
        Replay replay = new Replay();

        System.out.println("-------------------------");
        System.out.println("--- WELCOME TO MAKE11 ---");
        System.out.println("-------------------------");

        highScoreTable.loadFromFile("highscores.txt"); //Loads highscores from a text file
        highScoreTable.sortScores();
        highScoreTable.printScores(); //Display the current highscores
        List<Card> playerHand = deck.deal(5); //Deals the players deck
        while (true) {

            System.out.println("\n----------- Round " + roundNum + " -----------");

            Card computerCard = deck.deal(1).get(0); //Retrieves one card from the deck
            System.out.println("\nComputer Card: " + computerCard); // Output the computer card

            System.out.println("\nSelect a card to make 11, or select the same suit to continue the run");

            System.out.println("\nPlayer's hand:"); //Output the players hand
            for (int i = 0; i < playerHand.size(); i++) {
                Card card = playerHand.get(i);
                System.out.println((i + 1) + ": " + card.getRank() + " of " + card.getSuit());
            }

            try {
                int numChoice;

                do {
                    System.out.println("\nEnter your selection: ");

                    while (!scanner.hasNextInt()) {
                        System.out.println("Please enter a valid number (1 - 5)");
                        scanner.nextLine(); // Consumes the invalid input
                    }

                    numChoice = scanner.nextInt();
                    scanner.nextLine(); // Consumes the newline character

                    if (numChoice < 1 || numChoice > playerHand.size()) {
                        System.out.println("Please select a valid number (1 - 5)");
                    }
                }
                while (numChoice < 1 || numChoice > playerHand.size());

                Card selectedCard = playerHand.get(numChoice - 1);

                if (make11(selectedCard, computerCard)) {
                    if (!deck.isEmpty()) {
                        System.out.println("You made 11! You scored 1 point");
                        outcome = "The user made 11! Point scored";
                        if (hasPictureCard(playerHand, selectedCard)){ // Checks the player's hand to see if there are any picture cards are present
                            replacePictureCard(scanner, playerHand, deck, selectedCard);
                        }

                        playerHand.set(numChoice - 1, deck.deal(1).get(0)); // Card is replaced in the player's hand after the current player hand is checked for picture cards
                        Round saveCurrentRound = new Round((ArrayList<Card>) playerHand, computerCard, selectedCard, outcome);
                        replay.addRoundSave(saveCurrentRound);
                        totalScore++;
                        roundNum++;
                    }
                    else
                    {
                        System.out.println("The Deck is Empty. Game Over!");
                        System.out.println("\nTotal score is " + totalScore);
                        outcome = "Game over!";
                        Round saveCurrentRound = new Round((ArrayList<Card>) playerHand, computerCard, selectedCard, outcome);
                        replay.addRoundSave(saveCurrentRound);
                        if (highScoreTable.isHighScore(totalScore)) {
                            System.out.println("New High Score entry... Please enter your name");
                            playerName = scanner.nextLine();
                            highScoreTable.addScore(playerName, totalScore);
                            highScoreTable.sortScores();
                            highScoreTable.saveToFile("highscores.txt");
                            highScoreTable.printScores();
                        }
                        break;
                    }
                }
                else if (selectedCard.sameSuit(computerCard)) {
                    if (!deck.isEmpty()) {
                        playerHand.set(numChoice - 1, deck.deal(1).get(0));
                        System.out.println("You matched suits!");
                        outcome = "The user matched suits! No points scored";
                        Round saveCurrentRound = new Round((ArrayList<Card>) playerHand, computerCard, selectedCard, outcome);
                        replay.addRoundSave(saveCurrentRound);
                        roundNum++;
                    }
                    else
                    {
                        System.out.println("The Deck is Empty. Game Over!");
                        System.out.println("\nTotal score is " + totalScore);
                        outcome = "Game over!";
                        Round saveCurrentRound = new Round((ArrayList<Card>) playerHand, computerCard, selectedCard, outcome);
                        replay.addRoundSave(saveCurrentRound);
                        showReplay(scanner, replay, totalScore);
                        if (highScoreTable.isHighScore(totalScore)) {
                            System.out.println("New High Score entry... Please enter your name");
                            playerName = scanner.nextLine();
                            highScoreTable.addScore(playerName, totalScore);
                            highScoreTable.sortScores();
                            highScoreTable.saveToFile("highscores.txt");
                            highScoreTable.printScores();

                        }
                        break;
                    }
                }
                else {
                    System.out.println("You did not make 11 or match suits. Game Over!");
                    System.out.println("\nTotal score is " + totalScore);
                    outcome = "Game over!";
                    Round saveCurrentRound = new Round((ArrayList<Card>) playerHand, computerCard, selectedCard, outcome);
                    replay.addRoundSave(saveCurrentRound);
                    showReplay(scanner, replay, totalScore);
                    if (highScoreTable.isHighScore(totalScore)) {
                        System.out.println("New High Score entry... Please enter your name");
                        playerName = scanner.nextLine();
                        highScoreTable.addScore(playerName, totalScore);
                        highScoreTable.sortScores();
                        highScoreTable.saveToFile("highscores.txt");
                        highScoreTable.printScores();
                        }
                    break; //Exits the loop if the user does not make 11
                }
                System.out.println("Total Score: " + totalScore);
            }
            catch (InputMismatchException e) {
                System.out.println("Please enter a valid number (1-5).");
                scanner.next();
            }
        }
    }
    public static boolean make11(Card card1,Card card2) {
        int rank1 = card1.getValue();
        int rank2 = card2.getValue();
        return (rank1 + rank2) == 11;
    }

    private static void showReplay(Scanner scanner, Replay replay, int totalScore) {
        String watchReplay;
        HighScoreTable highScoreTable = new HighScoreTable();
        do {
            System.out.println("Do you want to watch a replay? (yes/no)");
            watchReplay = scanner.nextLine().toLowerCase();
            if ("yes".equalsIgnoreCase(watchReplay)) {
                replay.displayReplay();
            } else if ("no".equalsIgnoreCase(watchReplay)) {
                System.out.println("The user chose not to watch the replay!");
            } else {
                System.out.println("Invalid input. Would you like to watch a replay (yes/no)");
            }
        } while (!watchReplay.equals("yes") && !watchReplay.equals("no"));
    }

    public static boolean hasPictureCard(List<Card> playerHand, Card selectedCard) { // Method that checks if there is a picture card in the player's hand, excluding the card selected by the user
        for (Card card : playerHand) {
            if (card.isPictureCard() && !card.equals(selectedCard)) {
                return true; // Picture card found in the hand and the picture card found has not been played yet by the user
            }
        }
        return false; // No picture card found in the hand
    }

    public static void replacePictureCard(Scanner scanner, List<Card> playerHand, Deck deck, Card selectedCard){ // Method that allows player's to replace picture cards in their hand
        boolean validAnswer = false;

        do {
            System.out.println("Do you want to replace a picture card? (yes/no)");
            String replaceCardInput = scanner.nextLine().toLowerCase(); // Take user input and convert the input to lowercase

            if ("yes".equalsIgnoreCase(replaceCardInput)) { // Checks if the user wants to replace a picture card
                System.out.println("Select the picture card (1-5) you want to replace:");

                try {
                    int pictureCardPosition = Integer.parseInt(scanner.nextLine()); // Stores the user's choice for the picture card position

                    // Check if the chosen position is valid and contains a picture card
                    if (pictureCardPosition >= 1 && pictureCardPosition <= playerHand.size() && playerHand.get(pictureCardPosition - 1).isPictureCard()) {
                        Card replacedCard = playerHand.get(pictureCardPosition - 1);

                        if (replacedCard.isPictureCard() && !replacedCard.equals(selectedCard)) { // Check if the selected card is a picture card and hasn't been played yet
                            playerHand.set(pictureCardPosition - 1, deck.deal(1).get(0));
                            System.out.println("Picture card: " + replacedCard.getRank() + " of " + replacedCard.getSuit() + " replaced successfully.");
                            validAnswer = true;
                        }
                        else{
                            System.out.println("Invalid card selected. No cards were replaced.");
                        }
                    } else {
                        System.out.println("Invalid card selected. No cards were replaced.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter select a valid number (1-5).");
                }
            } else if ("no".equals(replaceCardInput)) {
                System.out.println("You chose not to replace a picture card.");
                validAnswer = true;
            } else {
                System.out.println("Please enter a valid answer (yes/no).");
            }
        }
        while (!validAnswer);
    }
}