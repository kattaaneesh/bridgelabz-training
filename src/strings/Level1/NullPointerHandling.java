package strings.Level1;
public class NullPointerHandling {

    static void generateException() {
        String text = null;
        System.out.println(text.length());
    }

    static void handleException() {
        try {
            generateException();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled");
        } catch (RuntimeException e) {
            System.out.println("Runtime exception handled");
        }
    }

    public static void main(String[] args) {
        handleException();
    }
}