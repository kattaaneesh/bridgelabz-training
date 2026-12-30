package methods.Level3;
public class EmployeeBonus {

    static double[][] generateEmployees() {
        double[][] employees = new double[10][2];

        for (int i = 0; i < employees.length; i++) {
            employees[i][0] = 10000 +
                    (int) (Math.random() * 90000);

            employees[i][1] = 1 +
                    (int) (Math.random() * 10);
        }

        return employees;
    }

    static double[][] calculateBonus(double[][] employees) {
        double[][] result = new double[employees.length][2];

        for (int i = 0; i < employees.length; i++) {
            double salary = employees[i][0];
            double service = employees[i][1];

            double rate = service > 5 ? 0.05 : 0.02;
            double bonus = salary * rate;

            result[i][0] = salary + bonus;
            result[i][1] = bonus;
        }

        return result;
    }

    static void displayResults(
            double[][] oldData, double[][] newData) {

        double totalOld = 0;
        double totalNew = 0;
        double totalBonus = 0;

        System.out.println("Employee\tOld Salary\tService\tNew Salary\tBonus");

        for (int i = 0; i < oldData.length; i++) {
            System.out.printf("%d\t\t%.2f\t\t%.0f\t%.2f\t\t%.2f%n",
                    i + 1, oldData[i][0], oldData[i][1],
                    newData[i][0], newData[i][1]);

            totalOld += oldData[i][0];
            totalNew += newData[i][0];
            totalBonus += newData[i][1];
        }

        System.out.println("Total old salary: " + totalOld);
        System.out.println("Total new salary: " + totalNew);
        System.out.println("Total bonus: " + totalBonus);
    }

    public static void main(String[] args) {
        double[][] employees = generateEmployees();
        double[][] updated = calculateBonus(employees);

        displayResults(employees, updated);
    }
}