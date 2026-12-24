import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Enter base and height in inches.
        System.out.print("Enter base in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = input.nextDouble();

        double areaSquareInches = 0.5 * base * height;
        double areaSquareCm = areaSquareInches * 6.4516;

        System.out.println("Area in square inches is " + areaSquareInches);
        System.out.println("Area in square centimeters is " + areaSquareCm);

        input.close();
    }
}
