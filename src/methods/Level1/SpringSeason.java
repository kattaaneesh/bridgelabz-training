package methods.Level1;
public class SpringSeason {

    static boolean isSpringSeason(int month, int day) {
        if (month < 1 || month > 12 || day < 1 || day > 31)
            return false;

        if (month == 3 && day >= 20)
            return true;

        if (month == 4 || month == 5)
            return true;

        if (month == 6 && day <= 20)
            return true;

        return false;
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java SpringSeason month day");
            return;
        }

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        if (isSpringSeason(month, day))
            System.out.println("Its a Spring Season");
        else
            System.out.println("Not a Spring Season");
    }
}