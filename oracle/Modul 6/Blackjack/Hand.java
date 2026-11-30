

public class Hand {
    private Card[] cards;
    private int cardCount;

    public Hand() {
        cards = new Card[5];
        cardCount = 0;
    }

    public void addCard(Card card) {
        if (cardCount < 5 && card != null) {
            cards[cardCount] = card;
            cardCount++;
        }
    }

    public int getTotal() {
        int total = 0;
        int aceCount = 0;

        for (int i = 0; i < cardCount; i++) {
            total += cards[i].getValue();

            if (cards[i].isAce()) {
                aceCount++;
            }
        }

        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }

    public int getCardCount() {
        return cardCount;
    }

    public void displayHand() {
        for (int i = 0; i < cardCount; i++) {
            System.out.println(cards[i]);
        }

        System.out.println("Total points: " + getTotal());
    }
}
