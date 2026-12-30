package strings.Level2;
import java.util.Scanner;

public class StringTrim {

    static int[] findTrimIndexes(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start <= end && text.charAt(start) == ' ')
            start++;

        while (end >= start && text.charAt(end) == ' ')
            end--;

        return new int[]{start, end + 1};
    }

    static String createSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++)
            result += text.charAt(i);

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text with spaces: ");
        String text = sc.nextLine();

        int[] indexes = findTrimIndexes(text);

        String result1 = createSubstring(
                text, indexes[0], indexes[1]);

        String result2 = text.trim();

        System.out.println("User-defined trim: [" + result1 + "]");
        System.out.println("Built-in trim: [" + result2 + "]");
        System.out.println("Results match: " + result1.equals(result2));

        sc.close();
    }
}