import java.util.Random;
import java.util.Scanner;

public class Craps {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        String playAgain;

        System.out.println("=== Welcome to Craps! ===");

        do {
            System.out.println("\n=== New Game ===");

            // Roll two dice
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int sum = die1 + die2;

            // Display dice and sum
            System.out.println("Die 1: " + die1);
            System.out.println("Die 2: " + die2);
            System.out.println("Sum: " + sum);

            // Check for craps (loss)
            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You crapped out and lost!");
            }

            // Check for natural (win)
            else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You won!");
            }

            // Establish the point
            else {
                int point = sum;

                System.out.println("The point is now: " + point);
                System.out.println("Keep rolling to make your point!");

                boolean gameOver = false;

                // Continue rolling until point or 7
                while (!gameOver) {

                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.println("\nDie 1: " + die1);
                    System.out.println("Die 2: " + die2);
                    System.out.println("Sum: " + sum);

                    // Player makes the point
                    if (sum == point) {
                        System.out.println("Made the point! You won!");
                        gameOver = true;
                    }

                    // Player rolls a 7
                    else if (sum == 7) {
                        System.out.println("You rolled a 7! You lost!");
                        gameOver = true;
                    }

                    // Player must keep rolling
                    else {
                        System.out.println("Trying for point: " + point);
                        System.out.println("Roll again!");
                    }
                }
            }

            // Ask to play again
            System.out.print("\nPlay again? [Y/N]: ");
            playAgain = in.nextLine();

            // Validate play again input
            while (!playAgain.equalsIgnoreCase("Y") &&
                    !playAgain.equalsIgnoreCase("N")) {

                System.out.println("Invalid choice! Enter Y or N.");
                System.out.print("Play again? [Y/N]: ");
                playAgain = in.nextLine();
            }

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("\nThanks for playing Craps!");

        in.close();
    }
}