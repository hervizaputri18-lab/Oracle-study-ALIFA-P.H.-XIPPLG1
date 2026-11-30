import java.util.Scanner;

public class TestAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] scores = new int[5];
        int total = 0;
        double average;

        for (int i = 0; i < 5; i++) {
            System.out.print("Masukkan nilai tes ke-" + (i + 1) + ": ");
            scores[i] = input.nextInt();
            total += scores[i];
        }

        average = (double) total / 5;

        System.out.println("Total nilai: " + total);
        System.out.println("Rata-rata nilai: " + average);

        input.close();
    }
}