
public class Main {
    public static void main(String[] args) {

        int suitNumber = (int)(Math.random() * 4 + 1);
        int faceNumber = (int)(Math.random() * 13 + 1);

        Card newCard = new Card(suitNumber, faceNumber);

        int suitNumber2 = (int)(Math.random() * 4 + 1);
        int faceNumber2 = (int)(Math.random() * 13 + 1);

        Card secondCard = new Card(suitNumber2, faceNumber2);

        System.out.println(newCard);
        System.out.println(secondCard);

        int total = newCard.getPoints() + secondCard.getPoints();

        System.out.println("Total points: " + total);
    }
}