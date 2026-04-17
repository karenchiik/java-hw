import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        AuthService auth = new AuthService();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputUtil.readInt(SC, "Ваш вибір: ");

            try {
                switch (choice) {
                    case 1:
                        register(auth);
                        break;
                    case 2:
                        deleteUser(auth);
                        break;
                    case 3:
                        doAction(auth);
                        break;
                    case 4:
                        addForbidden(auth);
                        break;
                    case 5:
                        auth.printUsers();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Вихід.");
                        break;
                    default:
                        System.out.println("Невірний пункт меню.");
                }
            } catch (UserException e) {
                System.out.println("Помилка: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== Меню ===");
        System.out.println("1 - Додати користувача");
        System.out.println("2 - Видалити користувача (за ім’ям)");
        System.out.println("3 - Дія від користувача (аутентифікація)");
        System.out.println("4 - Додати заборонений пароль");
        System.out.println("5 - Показати користувачів");
        System.out.println("0 - Вихід");
    }

    private static void register(AuthService auth) throws UserException {
        String username = InputUtil.readLineNotEmpty(SC, "Введіть ім’я користувача: ");
        String password = InputUtil.readLineNotEmpty(SC, "Введіть пароль: ");
        auth.register(username, password);
        System.out.println("Користувача додано.");
    }

    private static void deleteUser(AuthService auth) throws UserException {
        String username = InputUtil.readLineNotEmpty(SC, "Введіть ім’я користувача для видалення: ");
        auth.deleteByUsername(username);
        System.out.println("Користувача видалено.");
    }

    private static void doAction(AuthService auth) throws UserException {
        String username = InputUtil.readLineNotEmpty(SC, "Ім’я користувача: ");
        String password = InputUtil.readLineNotEmpty(SC, "Пароль: ");
        auth.authenticate(username, password);
        System.out.println("Користувача аутентифіковано.");
    }

    private static void addForbidden(AuthService auth) throws UserException {
        String bad = InputUtil.readLineNotEmpty(SC, "Введіть пароль, який треба заборонити: ");
        auth.addForbiddenPassword(bad);
        System.out.println("Додано в список заборонених.");
    }
}

