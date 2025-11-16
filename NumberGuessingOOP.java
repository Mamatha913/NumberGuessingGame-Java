import java.util.Random;
import java.util.Scanner;

class Game {
    private int randomNumber;
    private int attempts;

    public Game() {
        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1;
        attempts = 0;
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        int guess = 0;

        System.out.println("=== Number Guessing Game ===");

        while (guess != randomNumber) {
            System.out.print("Enter your guess (1-100): ");
            guess = sc.nextInt();
            attempts++;

            if (guess > randomNumber) {
                System.out.println("Too High!");
            } else if (guess < randomNumber) {
                System.out.println("Too Low!");
            } else {
                System.out.println("🎉 Correct! You guessed in " + attempts + " attempts.");
            }
        }
    }
}

public class NumberGuessingOOP {
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}
