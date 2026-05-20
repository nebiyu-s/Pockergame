import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Scanner is used to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Infinite loop so menu keeps showing until user exits
        while (true) {

            System.out.println("\n=== POKER GAME ===");
            System.out.println("1. Play Game");
            System.out.println("2. Exit");
            System.out.print("Choose: ");

            // Read user menu choice
            int choice = scanner.nextInt();

            if (choice == 1) {

                // Create a new game and start it
                PokerGame game = new PokerGame();
                game.startGame();

            } 
            else if (choice == 2) {

                // Exit message and break loop
                System.out.println("Goodbye!");
                break;

            } 
            else {

                // Handle wrong input
                System.out.println("Invalid choice, try again.");

            }
        }

        // Close scanner to free resources
        scanner.close();
    }
}