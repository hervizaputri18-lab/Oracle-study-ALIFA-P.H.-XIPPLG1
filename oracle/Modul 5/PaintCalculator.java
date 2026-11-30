
import java.util.Scanner;

public class PaintCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter room height (feet): ");
        double height = input.nextDouble();

        System.out.print("Enter room length (feet): ");
        double length = input.nextDouble();

        System.out.print("Enter room width (feet): ");
        double width = input.nextDouble();

        // Calculate total area of walls and ceiling
        double area = (2 * height * length)
                    + (2 * height * width)
                    + (length * width);

        // Find the cheapest combination of paint cans
        int maxLarge = (int) Math.ceil(area / 1500.0);

        int bestLarge = 0;
        int bestSmall = 0;
        double minCost = Double.MAX_VALUE;

        for (int large = 0; large <= maxLarge; large++) {
            double remainingArea = area - (large * 1500);

            int small = 0;

            if (remainingArea > 0) {
                small = (int) Math.ceil(remainingArea / 300.0);
            }

            double cost = (large * 15) + (small * 4);

            if (cost < minCost) {
                minCost = cost;
                bestLarge = large;
                bestSmall = small;
            }
        }

        System.out.println("\nTotal area to paint: "
                + area + " square feet");

        System.out.println("5-liter cans needed: " + bestLarge);
        System.out.println("1-liter cans needed: " + bestSmall);

        System.out.printf("Total cost: $%.2f%n", minCost);

        input.close();
    }
}
