import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Card[] hand = new Card[5];
        int total = 0;
        int count = 0;
        String choice = "y";

        // Dua kartu pertama
        while (count < 2) {
            int suit = (int)(Math.random() * 4 + 1);
            int face = (int)(Math.random() * 13 + 1);

            hand[count] = new Card(suit, face);
            total += hand[count].getPoints();

            count++;
        }

        System.out.println("=== BLACKJACK ===");

        // Menampilkan dua kartu pertama
        for (int i = 0; i < count; i++) {
            System.out.println(hand[i]);
        }

        System.out.println("Total points: " + total);

        // Menambahkan kartu
        while (total <= 21 && count < 5
                && choice.equalsIgnoreCase("y")) {

            System.out.print("Do you want another card? (y/n): ");
            choice = input.nextLine();

            if (choice.equalsIgnoreCase("y")) {
                int suit = (int)(Math.random() * 4 + 1);
                int face = (int)(Math.random() * 13 + 1);

                hand[count] = new Card(suit, face);
                total += hand[count].getPoints();

                System.out.println("\nNew card:");
                System.out.println(hand[count]);

                count++;

                System.out.println("\nYour hand:");

                for (int i = 0; i < count; i++) {
                    System.out.println(hand[i]);
                }

                System.out.println("Total points: " + total);
            }
        }

        if (total > 21) {
            System.out.println("You lose! Total exceeds 21.");
        } else {
            System.out.println("Game finished.");
        }

        input.close();
    }
}