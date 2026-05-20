import java.util.ArrayList;
import java.util.Collections;

public class Deck {

    // This list holds all 52 cards in the deck
    ArrayList<Card> cards = new ArrayList<>();

    // Constructor: builds a full deck when we create a Deck object
    public Deck() {

        // All possible card suits
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        // All possible card values
        String[] values = {"A","2","3","4","5","6","7","8","9","10","J","Q","K"};

        // Create every combination of suit and value (52 cards total)
        for(String suit : suits) {
            for(String value : values) {
                cards.add(new Card(suit, value)); // add each card to the deck
            }
        }
    }

    // Randomly shuffles the deck
    public void shuffle() {
        Collections.shuffle(cards);
    }

    // Gives (removes) the top card from the deck
    public Card deal() {
        return cards.remove(0);
    }
}