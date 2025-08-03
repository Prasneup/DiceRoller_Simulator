import java.util.Random;
import java.util.Scanner;

public class DiceRoller {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int[] counts = new int[6];  // Count for 1 to 6
        String choice;

        System.out.println("🎲 Welcome to Dice Roller Simulator!");

        do {
            int roll = random.nextInt(6) + 1;  // Roll between 1–6
            System.out.println("You rolled: " + roll);
            counts[roll - 1]++;

            System.out.print("Roll again? (y/n): ");
            choice = scanner.nextLine().trim().toLowerCase();
        } while (choice.equals("y"));

        System.out.println("\n📊 Dice Roll Summary:");
        for (int i = 0; i < counts.length; i++) {
            System.out.println("Number " + (i + 1) + " appeared " + counts[i] + " times");
        }

        scanner.close();
    }
}
