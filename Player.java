import java.util.ArrayList;

public class Player {

    // Player's name (e.g., "You", "Computer")
    String name;

    // This stores the cards the player has in their hand
    ArrayList<Card> hand = new ArrayList<>();

    // Starting chips for the player
    int chips = 100;

    // Constructor: sets the player's name when created
    public Player(String name) {
        this.name = name;
    }

    // Adds a card to the player's hand
    public void addCard(Card card) {
        hand.add(card);
    }

    // Returns the player's current hand
    public ArrayList<Card> getHand() {
        return hand;
    }

    // Returns how many chips the player has
    public int getChips() {
        return chips;
    }

    // Reduces player's chips when they bet or lose
    public void removeChips(int amount) {
        chips -= amount;
    }
}