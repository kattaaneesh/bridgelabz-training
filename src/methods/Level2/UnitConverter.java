package methods.Level2;
import java.util.Scanner;

public class UnitConverter {

    static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    static double poundsToKg(double pounds) {
        return pounds * 0.453592;
    }

    static double kgToPounds(double kg) {
        return kg * 2.20462;
    }

    static double gallonsToLiters(double gallons) {
        return gallons * 3.78541;
    }

    static double litersToGallons(double liters) {
        return liters * 0.264172;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        System.out.print("Enter Celsius: ");
        double celsius = sc.nextDouble();

        System.out.print("Enter pounds: ");
        double pounds = sc.nextDouble();

        System.out.print("Enter kilograms: ");
        double kg = sc.nextDouble();

        System.out.print("Enter gallons: ");
        double gallons = sc.nextDouble();

        System.out.print("Enter liters: ");
        double liters = sc.nextDouble();

        System.out.println("Fahrenheit to Celsius: "
                + fahrenheitToCelsius(fahrenheit));
        System.out.println("Celsius to Fahrenheit: "
                + celsiusToFahrenheit(celsius));
        System.out.println("Pounds to kilograms: "
                + poundsToKg(pounds));
        System.out.println("Kilograms to pounds: "
                + kgToPounds(kg));
        System.out.println("Gallons to liters: "
                + gallonsToLiters(gallons));
        System.out.println("Liters to gallons: "
                + litersToGallons(liters));

        sc.close();
    }
}