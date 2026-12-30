package methods.Level2;
import java.util.Scanner;

public class FriendsComparison {

    static String findYoungest(int[] ages, String[] names) {
        int index = 0;

        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[index])
                index = i;
        }

        return names[index];
    }

    static String findTallest(double[] heights, String[] names) {
        int index = 0;

        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[index])
                index = i;
        }

        return names[index];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = sc.nextInt();

            System.out.print("Enter height of " + names[i] + ": ");
            heights[i] = sc.nextDouble();
        }

        System.out.println("Youngest: " + findYoungest(ages, names));
        System.out.println("Tallest: " + findTallest(heights, names));

        sc.close();
    }
}