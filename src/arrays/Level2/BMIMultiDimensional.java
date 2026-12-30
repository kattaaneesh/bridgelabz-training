package arrays.Level2;
import java.util.Scanner;

public class BMIMultiDimensional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of people: ");
        int n = sc.nextInt();

        double[][] person = new double[n][3];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter weight in kg: ");
            person[i][0] = sc.nextDouble();

            System.out.print("Enter height in metres: ");
            person[i][1] = sc.nextDouble();

            if (person[i][0] <= 0 || person[i][1] <= 0) {
                System.out.println("Invalid input");
                sc.close();
                return;
            }

            person[i][2] = person[i][0] /
                    (person[i][1] * person[i][1]);
        }

        System.out.println("Weight\tHeight\tBMI");

        for (int i = 0; i < n; i++) {
            System.out.printf("%.2f\t%.2f\t%.2f%n",
                    person[i][0], person[i][1], person[i][2]);
        }

        sc.close();
    }
}