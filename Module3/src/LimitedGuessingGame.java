import java.util.Random;
import java.util.Scanner;

public class LimitedGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // --- 1. INITIAL SETUP ---
        final int MIN_NUM = 1;
        final int MAX_NUM = 20;
        final int MAX_TRIES = 3;

        int secretNumber = random.nextInt(MAX_NUM - MIN_NUM + 1) + MIN_NUM;

        int attempts = 0;
        boolean guessedCorrectly = false;

        // --- 2. GET USER NAME ---
        // Display a simple prompt before the main dashboard starts
        System.out.println("-------------------------------------------------");
        System.out.print("Please enter your name to start the game: ");
        String playerName = scanner.nextLine();
        System.out.println("-------------------------------------------------");

        // --- 3. GAME DASHBOARD START ---

        // Ensure the player name doesn't break the layout too much
        String greeting = (playerName.length() > 15) ? playerName.substring(0, 15) + "..." : playerName;

        System.out.println("*************************************************");
        System.out.println("* 👻 Ghost's Secret Number Game 👻       *");
        System.out.println("*************************************************");
        System.out.printf("| Welcome, %-40s|\n", greeting + "!");
        System.out.println("-------------------------------------------------");
        System.out.println("| I'm thinking of a number between " + MIN_NUM + " and " + MAX_NUM + ". |");
        System.out.println("-------------------------------------------------");

        // --- Hint Section ---
        System.out.println("|             *** Your Special Hints *** |");
        System.out.println("-------------------------------------------------");

        // Hint 1: Parity (Even or Odd)
        String parityHint = (secretNumber % 2 == 0) ? "The number is **EVEN**." : "The number is **ODD**.";
        System.out.printf("| Hint 1: %-37s|\n", parityHint);

        // Hint 2: Range (High or Low Half)
        String rangeHint = (secretNumber <= MAX_NUM / 2)
                ? "The number is in the **lower half** (1 to " + (MAX_NUM / 2) + ")."
                : "The number is in the **upper half** (" + (MAX_NUM / 2 + 1) + " to " + MAX_NUM + ").";
        System.out.printf("| Hint 2: %-37s|\n", rangeHint);

        // Hint 3: Multiples (e.g., is it a multiple of 3 or 5?)
        String multipleHint = "";
        if (secretNumber % 5 == 0) {
            multipleHint = "The number is a multiple of 5.";
        } else if (secretNumber % 3 == 0) {
            multipleHint = "The number is a multiple of 3.";
        } else {
            multipleHint = "The number is not a multiple of 3 or 5.";
        }
        System.out.printf("| Hint 3: %-37s|\n", multipleHint);
        System.out.println("-------------------------------------------------");

        System.out.println("| Find the secret number. You have **" + MAX_TRIES + "** attempts!     |");
        System.out.println("*************************************************");

        // --- 4. Main Guessing Loop ---
        while (attempts < MAX_TRIES && !guessedCorrectly) {
            attempts++;

            System.out.print("ATTEMPT " + attempts + "/" + MAX_TRIES + " >>> Enter your guess: ");

            if (scanner.hasNextInt()) {
                int guess = scanner.nextInt();

                if (guess == secretNumber) {
                    // Correct Guess
                    guessedCorrectly = true;
                } else if (guess < secretNumber) {
                    System.out.println("  [RESULT] ❌ Nope! Higher. Try again.");
                } else {
                    System.out.println("  [RESULT] ❌ Nope! Lower. Try again.");
                }
            } else {
                // Handle non-integer input (doesn't count as an attempt)
                System.out.println("  [RESULT] 🚫 That's not a number! Try again with a whole number.");
                scanner.next(); // Clear the invalid input
                attempts--; // Roll back the attempt count
            }
        }

        // --- 5. Game End Summary ---
        System.out.println("\n*************************************************");
        if (guessedCorrectly) {
            System.out.printf("* 🎉 **SUCCESS!** %-32s*\n", "You found the secret number " + secretNumber + "!");
        } else {
            System.out.println("* 😔 **GAME OVER!** You ran out of tries.                       *");
            System.out.printf("* The secret number was: %-26s*\n", secretNumber);
            System.out.println("* Bad luck, try next later! Program closing.                    *");
        }
        System.out.println("*************************************************");

        scanner.close();
    }
}