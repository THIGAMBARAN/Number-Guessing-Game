import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        char playAgain;

        System.out.println("===== NUMBER GUESSING GAME =====");

        do {
            int secretNumber = random.nextInt(100) + 1; // 1 to 100
            int maxAttempts = 10;
            boolean guessedCorrectly = false;

            System.out.println("\nI have chosen a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {

                System.out.print("\nAttempt " + attempt + "/" + maxAttempts);
                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                if (guess == secretNumber) {
                    System.out.println("Congratulations! You guessed the number correctly.");

                    int roundScore = maxAttempts - attempt + 1;
                    totalScore += roundScore;

                    System.out.println("You earned " + roundScore + " points.");
                    guessedCorrectly = true;
                    break;
                } else if (guess > secretNumber) {
                    System.out.println("Too High! Try again.");
                } else {
                    System.out.println("Too Low! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nGame Over! You ran out of attempts.");
                System.out.println("The correct number was: " + secretNumber);
            }

            System.out.println("\nCurrent Score: " + totalScore);

            System.out.print("\nDo you want to play another round? (y/n): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("\n===== FINAL SCORE =====");
        System.out.println("Your Total Score: " + totalScore);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}
