import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kata pertama: ");
        String first = input.nextLine();

        System.out.print("Masukkan kata kedua: ");
        String second = input.nextLine();

        first = first.toLowerCase().replaceAll("[^a-z]", "");
        second = second.toLowerCase().replaceAll("[^a-z]", "");

        char[] word1 = first.toCharArray();
        char[] word2 = second.toCharArray();

        Arrays.sort(word1);
        Arrays.sort(word2);

        if (Arrays.equals(word1, word2)) {
            System.out.println("Kedua kata merupakan anagram.");
        } else {
            System.out.println("Kedua kata bukan anagram.");
        }

        input.close();
    }
}
