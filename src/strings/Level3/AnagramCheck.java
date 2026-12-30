package strings.Level3;
import java.util.Scanner;

public class AnagramCheck {

    static boolean checkAnagram(String first, String second) {
        if (first.length() != second.length())
            return false;

        int[] frequency1 = new int[256];
        int[] frequency2 = new int[256];

        for (int i = 0; i < first.length(); i++) {
            char a = first.charAt(i);
            char b = second.charAt(i);

            frequency1[a]++;
            frequency2[b]++;
        }

        for (int i = 0; i < 256; i++) {
            if (frequency1[i] != frequency2[i])
                return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first text: ");
        String first = sc.nextLine();

        System.out.print("Enter second text: ");
        String second = sc.nextLine();

        System.out.println("Are anagrams: " +
                checkAnagram(first, second));

        sc.close();
    }
}