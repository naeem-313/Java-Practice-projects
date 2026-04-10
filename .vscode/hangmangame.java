import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class hangmangame {

    public static void main(String[] args) {

        String filePath = "C:\\Users\\user\\Desktop\\Naeem.txt";

        ArrayList<String> words = new ArrayList<>();
        int wrongGuesses = 0;

        // Reading words from file
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line.trim());
            }

        } catch (FileNotFoundException e) {
            System.out.println("Could not find file");
            return;
        } catch (IOException e) {
            System.out.println("Something went wrong");
            return;
        }

        // Random word selection
        Random random = new Random();
        String word = words.get(random.nextInt(words.size()));

        Scanner sc = new Scanner(System.in);

        // Create hidden word
        ArrayList<Character> display = new ArrayList<>();
        for (int i = 0; i < word.length(); i++) {
            display.add('_');
        }

        System.out.println("*****************************************");
        System.out.println("WELCOME TO JAVA HANGMAN!");
        System.out.println("*****************************************");

        // Game loop
        while (wrongGuesses < 6) {

            System.out.println(getHangmanArt(wrongGuesses));

            System.out.print("Word: ");
            for (char c : display) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            char guess = sc.next().toLowerCase().charAt(0);

            if (word.indexOf(guess) >= 0) {
                System.out.println("Correct Guess!");

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        display.set(i, guess);
                    }
                }

                // Check win
                if (!display.contains('_')) {
                    System.out.println(getHangmanArt(wrongGuesses));
                    System.out.println("YOU WIN!");
                    System.out.println("The word is: " + word);
                    break;
                }

            } else {
                wrongGuesses++;
                System.out.println("Wrong Guess!");
            }
        }

        // Game over
        if (wrongGuesses >= 6) {
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.println("GAME OVER!");
            System.out.println("The word was: " + word);
        }

        sc.close();
    }

    // Hangman drawing
    static String getHangmanArt(int wrongGuesses) {
        return switch (wrongGuesses) {
            case 0 -> "";
            case 1 -> "  O";
            case 2 -> "  O\n  |";
            case 3 -> "  O\n /|";
            case 4 -> "  O\n /|\\";
            case 5 -> "  O\n /|\\\n /";
            case 6 -> "  O\n /|\\\n / \\";
            default -> "";
        };
    }
}