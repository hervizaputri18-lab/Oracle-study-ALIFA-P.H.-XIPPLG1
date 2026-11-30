
public class Card {
    String suit, name;
    int points;

    Card(int n1, int n2) {
        String[] suits = {
            "Hearts", "Diamonds", "Clubs", "Spades"
        };

        String[] names = {
            "Ace", "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "Jack", "Queen", "King"
        };

        suit = suits[n1 - 1];
        name = names[n2 - 1];

        if (n2 == 1) {
            points = 11;
        } else if (n2 >= 11) {
            points = 10;
        } else {
            points = n2;
        }
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public String getSuit() {
        return suit;
    }
}