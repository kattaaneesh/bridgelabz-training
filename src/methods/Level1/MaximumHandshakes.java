package methods.Level1;
import java.util.Scanner;

public class MaximumHandshakes {

    static int findMaximumHandshakes(int numberOfStudents) {
        int handshakes = numberOfStudents *
                (numberOfStudents - 1) / 2;

        return handshakes;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();

        if (numberOfStudents < 0) {
            System.out.println("Invalid input");
        } else {
            int result = findMaximumHandshakes(numberOfStudents);
            System.out.println("Maximum handshakes: " + result);
        }

        sc.close();
    }
}