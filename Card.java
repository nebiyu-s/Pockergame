public class Card {

    // These store the properties of a card (like "Hearts", "Ace")
    String suit;
    String value;

    // Constructor: runs when we create a new Card object
    public Card(String suit, String value) {
        this.suit = suit;   // sets the suit of the card
        this.value = value;  // sets the value of the card (like King, 7, Ace)
    }

    // This controls how the card looks when printed
    public String toString() {
        return value + " of " + suit;  // example output: "Ace of Spades"
    }
}