import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Deck deck = new Deck();
        deck.shuffle();

        Hand player = new Hand();
        Hand dealer = new Hand();

        // Membagikan dua kartu kepada pemain dan dealer
        player.addCard(deck.dealCard());
        dealer.addCard(deck.dealCard());
        player.addCard(deck.dealCard());
        dealer.addCard(deck.dealCard());

        System.out.println("=== BLACKJACK GAME ===");

        // Giliran pemain
        boolean playing = true;

        while (playing && player.getTotal() < 21
                && player.getCardCount() < 5) {

            System.out.println("\nYour cards:");
            player.displayHand();

            System.out.print("\nDo you want to hit or stand? (h/s): ");
            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("h")) {
                player.addCard(deck.dealCard());
            } else if (choice.equalsIgnoreCase("s")) {
                playing = false;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        System.out.println("\nYour final cards:");
        player.displayHand();

        // Giliran dealer
        System.out.println("\n=== DEALER'S TURN ===");

        while (dealer.getTotal() < 16
                && dealer.getCardCount() < 5) {
            dealer.addCard(deck.dealCard());
        }

        System.out.println("\nDealer's cards:");
        dealer.displayHand();

        // Menentukan pemenang
        int playerTotal = player.getTotal();
        int dealerTotal = dealer.getTotal();

        System.out.println("\n=== GAME RESULT ===");

        if (playerTotal > 21) {
            System.out.println("Dealer wins! You went over 21.");
        } else if (dealerTotal > 21) {
            System.out.println("You win! Dealer went over 21.");
        } else if (playerTotal > dealerTotal) {
            System.out.println("You win!");
        } else if (playerTotal < dealerTotal) {
            System.out.println("Dealer wins!");
        } else {
            System.out.println("It's a tie!");
        }

        input.close();
    }
}
