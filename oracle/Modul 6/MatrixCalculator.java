import java.util.Scanner;

public class MatrixCalculator {

    static Scanner input = new Scanner(System.in);
    static int[][] A = new int[2][2];
    static int[][] B = new int[2][2];

    public static void inputMatrix(int[][] matrix, String name) {
        System.out.println("Masukkan elemen matriks " + name + ":");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                matrix[i][j] = input.nextInt();
            }
        }
    }

    public static void displayMatrix(int[][] matrix) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void addMatrix() {
        int[][] result = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                result[i][j] = A[i][j] + B[i][j];
            }
        }

        displayMatrix(result);
    }

    public static void subtractMatrix() {
        int[][] result = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                result[i][j] = A[i][j] - B[i][j];
            }
        }

        displayMatrix(result);
    }

    public static void multiplyMatrix() {
        int[][] result = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        displayMatrix(result);
    }

    public static void main(String[] args) {
        char choice;

        do {
            System.out.println("\n=== MATRIX CALCULATOR ===");
            System.out.println("a. Masukkan Matriks A");
            System.out.println("b. Masukkan Matriks B");
            System.out.println("c. Tampilkan A + B");
            System.out.println("d. Tampilkan A - B");
            System.out.println("e. Tampilkan A * B");
            System.out.println("f. Keluar");
            System.out.print("Pilih menu: ");

            choice = input.next().toLowerCase().charAt(0);

            switch (choice) {
                case 'a':
                    inputMatrix(A, "A");
                    break;

                case 'b':
                    inputMatrix(B, "B");
                    break;

                case 'c':
                    addMatrix();
                    break;

                case 'd':
                    subtractMatrix();
                    break;

                case 'e':
                    multiplyMatrix();
                    break;

                case 'f':
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (choice != 'f');

        input.close();
    }
}