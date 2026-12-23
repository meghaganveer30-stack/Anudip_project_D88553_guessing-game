import java.util.Scanner;
import java.util.Random;

// Game Class
class NumberGuessingGame {

    private int secretNumber;
    private int attempts;

    // Constructor
    NumberGuessingGame() {
        Random random = new Random();

        secretNumber = random.nextInt(100) + 1;
        attempts = 0;
    }

    // Method to start the game
    void startGame() {

        Scanner sc = new Scanner(System.in);

        int guess;

        System.out.println("==================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("==================================");

        System.out.println("Guess a number between 1 and 100");

        do {

            System.out.print("\nEnter your guess: ");
            guess = sc.nextInt();

            attempts++;

            if (guess < secretNumber) {

                System.out.println("Too Low! Try Again.");

            }
            else if (guess > secretNumber) {

                System.out.println("Too High! Try Again.");

            }
            else {

                System.out.println("\nCongratulations! You Won!");

                System.out.println("Correct Number: " + secretNumber);

                System.out.println("Total Attempts: " + attempts);

            }

        } while (guess != secretNumber);

        System.out.println("==================================");
        System.out.println("           GAME OVER");
        System.out.println("==================================");
    }
}

// Main Class
public class main {

    public static void main(String[] args) {

        // Creating Object
        NumberGuessingGame game = new NumberGuessingGame();

        // Calling Method
        game.startGame();

    }
}
