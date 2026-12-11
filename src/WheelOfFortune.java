import java.util.Scanner;
import java.util.Random;
public class WheelOfFortune {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // List of words
        String[] words = {
                "JAVA", "APPLE", "COMPUTER", "SCHOOL", "PROGRAM"
        };

        // Choose a random word
        String word = words[random.nextInt(words.length)];

        // Store revealed letters
        boolean[] revealed = new boolean[word.length()];

        // Store already guessed letters
        boolean[] guessed = new boolean[26];

        int score = 0;
        int attempts = 6;
        int revealedCount = 0;

        System.out.println("Welcome to Wheel of Fortune!");

        // Main game
        while (attempts > 0 && revealedCount < word.length()) {

            // Display the word
            System.out.print("\nWord: ");

            for (int i = 0; i < word.length(); i++) {

                if (revealed[i]) {
                    System.out.print(word.charAt(i) + " ");
                } else {
                    System.out.print("_ ");
                }
            }

            System.out.println();

            System.out.println("Score: " + score);
            System.out.println("Attempts left: " + attempts);

            // Get a letter
            System.out.print("Guess a letter: ");
            String answer = input.nextLine().toUpperCase();

            // Check input
            if (answer.length() != 1 ||
                    answer.charAt(0) < 'A' ||
                    answer.charAt(0) > 'Z') {

                System.out.println("Please enter one letter from A to Z.");
                continue;
            }

            char letter = answer.charAt(0);

            // Check repeated letter
            if (guessed[letter - 'A']) {
                System.out.println("You already guessed this letter!");
                continue;
            }

            guessed[letter - 'A'] = true;

            boolean found = false;

            // Check every position in the word
            for (int i = 0; i < word.length(); i++) {

                if (word.charAt(i) == letter && !revealed[i]) {

                    revealed[i] = true;
                    score += 10;
                    revealedCount++;

                    found = true;
                }
            }

            // Show result
            if (found) {
                System.out.println("Correct letter!");
            } else {
                System.out.println("Wrong letter!");
                attempts--;
            }
        }

        // Final result
        System.out.println("\nGame Over!");

        if (revealedCount == word.length()) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose!");
        }

        System.out.println("The word was: " + word);
        System.out.println("Your final score: " + score);
    }
}

