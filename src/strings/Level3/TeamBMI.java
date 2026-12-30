package strings.Level3;
import java.util.Scanner;

public class TeamBMI {

    static String[][] calculateBMI(double[][] people) {
        String[][] result = new String[people.length][4];

        for (int i = 0; i < people.length; i++) {
            double weight = people[i][0];
            double height = people[i][1] / 100.0;
            double bmi = weight / (height * height);

            String status;

            if (bmi <= 18.4)
                status = "Underweight";
            else if (bmi <= 24.9)
                status = "Normal";
            else if (bmi <= 39.9)
                status = "Overweight";
            else
                status = "Obese";

            result[i][0] = String.valueOf(people[i][1]);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.format("%.2f", bmi);
            result[i][3] = status;
        }

        return result;
    }

    static void display(String[][] result) {
        System.out.println("Height\tWeight\tBMI\tStatus");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t" +
                    result[i][1] + "\t" +
                    result[i][2] + "\t" +
                    result[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] people = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            people[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            people[i][1] = sc.nextDouble();

            if (people[i][0] <= 0 || people[i][1] <= 0) {
                System.out.println("Invalid input");
                sc.close();
                return;
            }
        }

        display(calculateBMI(people));

        sc.close();
    }
}