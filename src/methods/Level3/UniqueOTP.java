package methods.Level3;
public class UniqueOTP {

    static int generateOTP() {
        return 100000 + (int) (Math.random() * 900000);
    }

    static boolean isUnique(int[] otps, int currentIndex) {
        for (int i = 0; i < currentIndex; i++) {
            if (otps[i] == otps[currentIndex])
                return false;
        }

        return true;
    }

    public static void main(String[] args) {
        int[] otps = new int[10];

        for (int i = 0; i < otps.length; i++) {
            do {
                otps[i] = generateOTP();
            } while (!isUnique(otps, i));
        }

        System.out.println("10 Unique OTP Numbers:");

        for (int otp : otps)
            System.out.println(otp);
    }
}