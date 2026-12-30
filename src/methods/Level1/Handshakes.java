package methods.Level1;
import java.util.Scanner;

public class Handshakes {

    static int calculateHandshakes(int students) {
        return students * (students - 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        if (students < 0) {
            System.out.println("Invalid number");
        } else {
            System.out.println("Maximum handshakes: "
                    + calculateHandshakes(students));
        }

        sc.close();
    }
}