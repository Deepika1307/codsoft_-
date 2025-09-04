import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        boolean playAgain = true;
        int totalScore = 0;
        int round = 1;

        while (playAgain) {
            int numberToGuess = random.nextInt(100) + 1; // 1–100
            int attemptsLeft = 10; // limit attempts
            boolean guessedCorrectly = false;

            System.out.println("\n--- Round " + round + " ---");
            System.out.println("Guess the number between 1 and 100. You have " + attemptsLeft + " attempts.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess;

                // Input validation
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid number!");
                    scanner.next(); // discard invalid input
                     continue;
                }

                guess = scanner.nextInt();
                attemptsLeft--;

                if (guess == numberToGuess) {
                    System.out.println("🎉 Correct! You guessed the number in " + (10 - attemptsLeft) + " attempts.");
                    guessedCorrectly = true;
                    totalScore += attemptsLeft + 1; // more points for fewer attempts used
                    break;
                } else if (guess > numberToGuess) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }

                if (attemptsLeft > 0) {
                    System.out.println("Attempts left: " + attemptsLeft);
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ Out of attempts! The correct number was: " + numberToGuess);
            }

            System.out.println("Your current score: " + totalScore);

            System.out.print("Do you want to play again? (y/n): ");
            String response = scanner.next();
            playAgain = response.equalsIgnoreCase("y");
            round++;
        }

        System.out.println("\nFinal Score: " + totalScore);
        System.out.println("Thanks for playing!");
        System.out.println("RATE US(OUT OF 5)");
        int ra  = scanner.nextInt();
        scanner.close();
}
}