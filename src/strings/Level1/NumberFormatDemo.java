package strings.Level1;
import java.util.Scanner;

public class NumberFormatDemo {

    static void generateException(String text) {
        int number = Integer.parseInt(text);
        System.out.println(number);
    }

    static void handleException(String text) {
        try {
            generateException(text);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException handled");
        } catch (RuntimeException e) {
            System.out.println("Runtime exception handled");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number as text: ");
        String text = sc.next();

        handleException(text);

        sc.close();
    }
}