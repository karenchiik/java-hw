import java.util.InputMismatchException;
import java.util.Scanner;

public final class InputUtil {
    private InputUtil() {
    }

    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = sc.nextInt();
                sc.nextLine(); // consume endline
                return v;
            } catch (InputMismatchException e) {
                sc.nextLine(); // drop bad token
                System.out.println("Будь ласка, введіть ціле число.");
            }
        }
    }

    public static String readLineNotEmpty(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine();
            if (s != null) {
                s = s.trim();
            }
            if (s != null && s.length() > 0) {
                return s;
            }
            System.out.println("Порожнє значення. Спробуйте ще раз.");
        }
    }
}

