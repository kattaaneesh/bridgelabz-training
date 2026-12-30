package methods.Level3;
import java.util.Scanner;

public class CollinearPoints {

    static boolean checkUsingSlope(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double slopeAB = (y2 - y1) * (x3 - x2);
        double slopeBC = (y3 - y2) * (x2 - x1);

        return Math.abs(slopeAB - slopeBC) < 0.000001;
    }

    static boolean checkUsingArea(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double area = 0.5 * Math.abs(
                x1 * (y2 - y3) +
                x2 * (y3 - y1) +
                x3 * (y1 - y2));

        return area < 0.000001;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter coordinates of point A:");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.println("Enter coordinates of point B:");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.println("Enter coordinates of point C:");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();

        System.out.println("Using slope: "
                + checkUsingSlope(x1, y1, x2, y2, x3, y3));

        System.out.println("Using area: "
                + checkUsingArea(x1, y1, x2, y2, x3, y3));

        sc.close();
    }
}