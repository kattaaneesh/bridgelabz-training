package strings.Level2;
import java.util.Scanner;


public class StudentScorecard {

    static int[][] generateMarks(int students) {
        int[][] marks = new int[students][3];

        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = 10 + (int) (Math.random() * 91);
            }
        }

        return marks;
    }

    static double[][] calculateResults(int[][] marks) {
        double[][] result = new double[marks.length][4];

        for (int i = 0; i < marks.length; i++) {
            double total = 0;

            for (int j = 0; j < 3; j++)
                total += marks[i][j];

            result[i][0] = total;
            result[i][1] = Math.round(total / 3 * 100.0) / 100.0;
            result[i][2] = Math.round(total / 300 * 10000.0) / 100.0;
        }

        return result;
    }

    static String[][] calculateGrades(double[][] result) {
        String[][] grades = new String[result.length][1];

        for (int i = 0; i < result.length; i++) {
            double percentage = result[i][2];

            if (percentage >= 80)
                grades[i][0] = "A";
            else if (percentage >= 70)
                grades[i][0] = "B";
            else if (percentage >= 60)
                grades[i][0] = "C";
            else if (percentage >= 50)
                grades[i][0] = "D";
            else if (percentage >= 40)
                grades[i][0] = "E";
            else
                grades[i][0] = "R";
        }

        return grades;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        int[][] marks = generateMarks(n);
        double[][] result = calculateResults(marks);
        String[][] grades = calculateGrades(result);

        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage\tGrade");

        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + "\t" +
                    marks[i][0] + "\t" +
                    marks[i][1] + "\t\t" +
                    marks[i][2] + "\t" +
                    result[i][0] + "\t" +
                    result[i][1] + "\t" +
                    result[i][2] + "%\t\t" +
                    grades[i][0]);
        }

        sc.close();
    }
}