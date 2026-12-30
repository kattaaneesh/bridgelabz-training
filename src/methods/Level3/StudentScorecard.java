package methods.Level3;
import java.util.Scanner;


public class StudentScorecard {

    static int[][] generateMarks(int students) {
        int[][] marks = new int[students][3];

        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = 10 +
                        (int) (Math.random() * 90);
            }
        }

        return marks;
    }

    static double[][] calculateResults(int[][] marks) {
        double[][] results = new double[marks.length][3];

        for (int i = 0; i < marks.length; i++) {
            int total = 0;

            for (int j = 0; j < 3; j++)
                total += marks[i][j];

            double average = (double) total / 3;
            double percentage = (double) total / 300 * 100;

            results[i][0] = total;
            results[i][1] = Math.round(average * 100) / 100.0;
            results[i][2] = Math.round(percentage * 100) / 100.0;
        }

        return results;
    }

    static void displayScorecard(
            int[][] marks, double[][] results) {

        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");

        for (int i = 0; i < marks.length; i++) {
            System.out.printf(
                    "%d\t%d\t%d\t\t%d\t%.0f\t%.2f\t%.2f%%%n",
                    i + 1, marks[i][0], marks[i][1],
                    marks[i][2], results[i][0],
                    results[i][1], results[i][2]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        if (students <= 0) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        int[][] marks = generateMarks(students);
        double[][] results = calculateResults(marks);

        displayScorecard(marks, results);

        sc.close();
    }
}