import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
   public static void main(String[] args) {

      Random random = new Random();
      Scanner scanner = new Scanner(System.in);

      int randomNumber = random.nextInt(100) + 1;
      int guess;
      int attempts = 0;

      System.out.println("Number Guessing Game");
      System.out.println("Guess a number between 1 and 100");

      do {
         System.out.print("Enter your guess: ");
         guess = scanner.nextInt();
         attempts++;

         if (guess > randomNumber) {
                System.out.println("Too High!");
            } else if (guess < randomNumber) {
                System.out.println("Too Low!");
            } else {
                System.out.println("Congratulations! You guessed the correct number");
            }

      } while (guess != randomNumber);

      System.out.println("Total Attempt: " + attempts);

      scanner.close();
   }
}
