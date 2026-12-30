package methods.Level1;
import java.util.Scanner;

public class ChocolateDistribution {

    public static int[] findRemainderAndQuotient(
            int chocolates, int children) {

        int eachChild = chocolates / children;
        int remaining = chocolates % children;

        return new int[]{eachChild, remaining};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int chocolates = sc.nextInt();

        System.out.print("Enter number of children: ");
        int children = sc.nextInt();

        if (chocolates < 0 || children <= 0) {
            System.out.println("Invalid input");
        } else {
            int[] result = findRemainderAndQuotient(
                    chocolates, children);

            System.out.println("Chocolates per child: " + result[0]);
            System.out.println("Remaining chocolates: " + result[1]);
        }

        sc.close();
    }
}