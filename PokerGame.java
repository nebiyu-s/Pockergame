import java.util.Scanner;

public class PokerGame {

    // Game components: deck and two players
    Deck deck;
    Player player;
    Player computer;

    // Scanner for user input during the game
    Scanner scanner = new Scanner(System.in);

    // Constructor: creates player and computer
    public PokerGame() {
        player = new Player("Player");
        computer = new Player("Computer");
    }

    public void startGame() {

        // Create a new deck for each round
        deck = new Deck();

        // clear hands for new round
        player.hand.clear();
        computer.hand.clear();

        deck.shuffle();

        System.out.println("\n=== NEW ROUND ===");
        System.out.println("Your chips: " + player.getChips());

        // Deal cards to both players
        dealCards();

        System.out.println("\nChoose action:");
        System.out.println("1. Fold");
        System.out.println("2. Call (10 chips)");
        System.out.println("3. Raise (20 chips)");
        System.out.print("Your choice: ");

        int choice = scanner.nextInt();

        // Player folds
        if (choice == 1) {
            System.out.println("You folded.");
            player.removeChips(10);
            System.out.println("Your chips: " + player.getChips());
            return;
        }

        // Player calls
        if (choice == 2) {
            System.out.println("You called.");
            player.removeChips(10);
        }

        // Player raises
        if (choice == 3) {
            System.out.println("You raised.");
            player.removeChips(20);
        }

        // Show both hands
        System.out.println("\nPlayer cards: " + player.getHand());
        System.out.println("Computer cards: " + computer.getHand());

        // Decide winner
        String result = determineWinner();

        System.out.println("\nResult: " + result);

        // Apply chip changes based on result
        applyChipRules(result);

        System.out.println("Your chips: " + player.getChips());
    }

    // Deals 2 cards to player and 2 to computer
    private void dealCards() {

        Card p1 = deck.deal();
        System.out.println("Player receives: " + p1);
        player.addCard(p1);

        Card p2 = deck.deal();
        System.out.println("Player receives: " + p2);
        player.addCard(p2);

        Card c1 = deck.deal();
        System.out.println("Computer receives: " + c1);
        computer.addCard(c1);

        Card c2 = deck.deal();
        System.out.println("Computer receives: " + c2);
        computer.addCard(c2);
    }

    // Simple winner logic based on matching cards
    private String determineWinner() {

        String v1 = player.getHand().get(0).value;
        String v2 = player.getHand().get(1).value;

        String c1 = computer.getHand().get(0).value;
        String c2 = computer.getHand().get(1).value;

        // If both cards match, score is 2, otherwise 1
        int playerScore = v1.equals(v2) ? 2 : 1;
        int computerScore = c1.equals(c2) ? 2 : 1;

        if (playerScore > computerScore) return "Player Wins!";
        if (computerScore > playerScore) return "Computer Wins!";
        return "Draw!";
    }

    // Updates chips based on game result
    private void applyChipRules(String result) {

        if (result.equals("Player Wins!")) {
            System.out.println("You win this round. No chip change.");
        }

        else if (result.equals("Computer Wins!")) {
            System.out.println("You lose this round. -10 chips");
            player.removeChips(10);
        }

        else {
            System.out.println("Draw. No chip change.");
        }
    }
}