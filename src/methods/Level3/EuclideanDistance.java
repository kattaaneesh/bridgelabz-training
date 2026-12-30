package methods.Level3;
import java.util.Scanner;

public class EuclideanDistance {

    static double calculateDistance(
            double x1, double y1, double x2, double y2) {

        return Math.sqrt(
                Math.pow(x2 - x1, 2) +
                Math.pow(y2 - y1, 2));
    }

    static double[] findLineEquation(
            double x1, double y1, double x2, double y2) {

        if (x1 == x2)
            return null;

        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;

        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1 and y1: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.print("Enter x2 and y2: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.println("Distance: "
                + calculateDistance(x1, y1, x2, y2));

        double[] line = findLineEquation(x1, y1, x2, y2);

        if (line == null) {
            System.out.println("Vertical line: x = " + x1);
        } else {
            System.out.println("Slope: " + line[0]);
            System.out.println("Y-intercept: " + line[1]);
            System.out.println("Equation: y = "
                    + line[0] + "x + " + line[1]);
        }

        sc.close();
    }
}