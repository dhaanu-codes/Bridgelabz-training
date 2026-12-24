import java.util.Scanner;

public class PowerWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base: ");
        int number = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        int result = 1;
        int i = 0;

        while (i < power) {
            result = result * number;
            i++;
        }

        System.out.println("Result: " + result);

        sc.close();
    }
}