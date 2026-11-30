public class ShapeDriver {
    public static void main(String[] args) {

        Shape shape1 = new Shape();
        Shape shape2 = new Shape(4, true);

        System.out.println("Shape 1:");
        System.out.println("Jumlah sisi: " + shape1.getNumSides());
        System.out.println("Regular: " + shape1.isRegular());

        System.out.println("\nShape 2:");
        System.out.println("Jumlah sisi: " + shape2.getNumSides());
        System.out.println("Regular: " + shape2.isRegular());
    }
}