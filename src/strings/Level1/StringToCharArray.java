package strings.Level1;
import java.util.Scanner;

public class StringToCharArray {

    static char[] convertToArray(String text) {
        char[] result = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            result[i] = text.charAt(i);
        }
        return result;
    }

    static boolean compareArrays(char[] a, char[] b) {
        if (a.length != b.length)
            return false;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i])
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.next();

        char[] userArray = convertToArray(text);
        char[] builtInArray = text.toCharArray();

        System.out.println("User-defined array: " + new String(userArray));
        System.out.println("Built-in array: " + new String(builtInArray));
        System.out.println("Arrays match: " +
                compareArrays(userArray, builtInArray));

        sc.close();
    }
}