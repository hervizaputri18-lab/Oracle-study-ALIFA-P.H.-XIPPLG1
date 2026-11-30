import java.util.Scanner;

public class SecretMessage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String message = "";

        int count = 0;

        while (count < 10) {
            System.out.print("Masukkan angka ke-" + (count + 1) + ": ");
            int number = input.nextInt();

            switch (number) {
                case 1:
                    message += "D";
                    break;
                case 2:
                    message += "W";
                    break;
                case 3:
                    message += "E";
                    break;
                case 4:
                    message += "L";
                    break;
                case 5:
                    message += "H";
                    break;
                case 6:
                    message += "O";
                    break;
                case 7:
                    message += "R";
                    break;
                default:
                    System.out.println("Angka tidak dikenal! Masukkan lagi.");
                    continue;
            }

            count++;
        }

        System.out.println("Pesan rahasia: " + message);

        input.close();
    }
}
