package arrays.Level2;
import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        double[] salary = new double[n];
        double[] bonus = new double[n];
        double[] newSalary = new double[n];
        int[] years = new int[n];

        double totalOld = 0, totalNew = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter salary: ");
            salary[i] = sc.nextDouble();

            System.out.print("Enter years of service: ");
            years[i] = sc.nextInt();

            if (salary[i] < 0 || years[i] < 0) {
                System.out.println("Invalid input");
                sc.close();
                return;
            }

            bonus[i] = salary[i] * (years[i] > 5 ? 0.05 : 0.02);
            newSalary[i] = salary[i] + bonus[i];

            totalOld += salary[i];
            totalNew += newSalary[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Employee " + (i + 1));
            System.out.println("Old Salary: " + salary[i]);
            System.out.println("Bonus: " + bonus[i]);
            System.out.println("New Salary: " + newSalary[i]);
        }

        System.out.println("Total Old Salary: " + totalOld);
        System.out.println("Total New Salary: " + totalNew);

        sc.close();
    }
}