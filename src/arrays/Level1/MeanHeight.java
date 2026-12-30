package arrays.Level1;
import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] height = new double[11];
        double sum = 0;

        for (int i = 0; i < height.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            height[i] = sc.nextDouble();
            sum += height[i];
        }

        System.out.println("Mean height = " + sum / height.length);
        sc.close();
    }
}