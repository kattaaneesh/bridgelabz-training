package methods.Level1;
import java.util.Scanner;

public class TriangularPark {

    static double calculateRounds(double side1,
                                  double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        double distance = 5000;

        return distance / perimeter;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first side in meters: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter second side in meters: ");
        double side2 = sc.nextDouble();

        System.out.print("Enter third side in meters: ");
        double side3 = sc.nextDouble();

        if (side1 <= 0 || side2 <= 0 || side3 <= 0 ||
                side1 + side2 <= side3 ||
                side1 + side3 <= side2 ||
                side2 + side3 <= side1) {
            System.out.println("Invalid triangle");
        } else {
            double rounds = calculateRounds(side1, side2, side3);
            System.out.printf("Required rounds: %.2f%n", rounds);
        }

        sc.close();
    }
}