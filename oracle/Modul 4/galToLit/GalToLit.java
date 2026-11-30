package galToLit;

import java.util.Scanner;

public class GalToLit {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // declare variables
        double gallons = 0;
        double liters = 0;

        // input
        System.out.print("Enter gallons: ");
        gallons = in.nextDouble();

        // calculation
        liters = gallons * 3.785;

        // output
        System.out.println(gallons + " gallons equals " + liters + " liters");

        in.close();
    }
}