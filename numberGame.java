import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    static final int LOW = 1;
    static final int HIGH = 100;
    static final int MAX_ATTEMPTS = 7;

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    // Keep asking until the user enters a valid whole number in range
    static int getGuess() {
        while (true) {
            System.out.print("Your guess (" + LOW + "-" + HIGH + "): ");
            String line = sc.nextLine().trim();
            try {
                int guess = Integer.parseInt(line);
                if (guess >= LOW && guess <= HIGH) {
                    return guess;
                }
                System.out.println("Number " + LOW + " aur " + HIGH + " ke beech mein daalo.");
            } catch (NumberFormatException e) {
                System.out.println("Sirf number daalo!");
            }
        }
    }

    // Play one round. Returns attempts used if won, otherwise -1
    static int playRound() {
        int secret = rand.nextInt(HIGH - LOW + 1) + LOW;
        System.out.println("\nMaine " + LOW + " se " + HIGH + " ke beech ek number socha hai.");
        System.out.println("Tumhare paas " + MAX_ATTEMPTS + " attempts hain.\n");

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            int guess = getGuess();

            if (guess == secret) {
                System.out.println("Correct! " + attempt + " attempt(s) mein guess kar liya.");
                return attempt;
            } else if (guess > secret) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }
            System.out.println("Attempts left: " + (MAX_ATTEMPTS - attempt) + "\n");
        }

        System.out.println("Game over! Sahi number " + secret + " tha.");
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("=== NUMBER GUESSING GAME ===");

        int roundsPlayed = 0;
        int roundsWon = 0;
        int totalAttempts = 0;

        while (true) {
            roundsPlayed++;
            int result = playRound();
            if (result != -1) {
                roundsWon++;
                totalAttempts += result;
            }

            System.out.println("\nScore: " + roundsWon + " won / " + roundsPlayed + " played");
            if (roundsWon > 0) {
                System.out.printf("Average attempts per win: %.1f%n", (double) totalAttempts / roundsWon);
            }

            System.out.print("\nPhir khelna hai? (y/n): ");
            String again = sc.nextLine().trim().toLowerCase();
            if (!again.equals("y")) {
                break;
            }
        }

        System.out.println("\n=== FINAL SCORE ===");
        System.out.println("Rounds played: " + roundsPlayed);
        System.out.println("Rounds won:    " + roundsWon);
        System.out.println("Thanks for playing!");
        sc.close();
    }
}
