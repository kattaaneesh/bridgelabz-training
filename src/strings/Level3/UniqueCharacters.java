package strings.Level3;
import java.util.Scanner;

public class UniqueCharacters {

    static int findLength(String text) {
        int count = 0;

        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }

        return count;
    }

    static char[] findUnique(String text) {
        int length = findLength(text);
        char[] unique = new char[length];
        int count = 0;

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (unique[j] == ch) {
                    found = true;
                    break;
                }
            }

            if (!found)
                unique[count++] = ch;
        }

        char[] result = new char[count];

        for (int i = 0; i < count; i++)
            result[i] = unique[i];

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        char[] result = findUnique(text);

        System.out.print("Unique characters: ");

        for (char ch : result)
            System.out.print(ch + " ");

        sc.close();
    }
}