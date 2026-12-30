package arrays.Level2;
import java.util.Scanner;

public class StudentGrade2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        int[][] marks = new int[students][subjects];

        for (int i = 0; i < students; i++) {
            System.out.println("Student " + (i + 1));

            for (int j = 0; j < subjects; j++) {
                System.out.print("Enter marks: ");
                marks[i][j] = sc.nextInt();

                if (marks[i][j] < 0 || marks[i][j] > 100) {
                    System.out.println("Invalid marks");
                    sc.close();
                    return;
                }
            }
        }

        for (int i = 0; i < students; i++) {
            int total = 0;

            for (int j = 0; j < subjects; j++) {
                total += marks[i][j];
            }

            double percentage = (double) total / subjects;

            char grade;

            if (percentage >= 80) {
                grade = 'A';
            } else if (percentage >= 70) {
                grade = 'B';
            } else if (percentage >= 60) {
                grade = 'C';
            } else if (percentage >= 50) {
                grade = 'D';
            } else if (percentage >= 40) {
                grade = 'E';
            } else {
                grade = 'R';
            }

            System.out.println("Student " + (i + 1));
            System.out.println("Total: " + total);
            System.out.println("Percentage: " + percentage);
            System.out.println("Grade: " + grade);
        }

        sc.close();
    }
}