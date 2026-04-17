public class AuthService {
    private static final int MAX_USERS = 15;

    private final String[] usernames = new String[MAX_USERS];
    private final String[] passwords = new String[MAX_USERS];
    private int userCount = 0;

    private final ForbiddenPasswords forbidden = new ForbiddenPasswords();

    public AuthService() {
        forbidden.addInitial("admin");
        forbidden.addInitial("pass");
        forbidden.addInitial("password");
        forbidden.addInitial("qwerty");
        forbidden.addInitial("ytrewq");
    }

    public void register(String username, String password) throws UserException {
        UsernameValidator.validate(username);
        PasswordValidator.validate(password, forbidden);

        if (findIndexByUsername(username) != -1) {
            throw new DuplicateUserException("Користувач з таким ім’ям вже існує.");
        }

        int free = findFreeSlot();
        if (free == -1) {
            throw new UserLimitException("Більше користувачів додати не можна (максимум " + MAX_USERS + ").");
        }

        usernames[free] = username;
        passwords[free] = password;
        userCount++;
    }

    public void deleteByUsername(String username) throws UserException {
        if (username == null) {
            throw new UserNotFoundException("Користувача не знайдено.");
        }

        int idx = findIndexByUsername(username);
        if (idx == -1) {
            throw new UserNotFoundException("Користувача з таким ім’ям не існує.");
        }

        usernames[idx] = null;
        passwords[idx] = null;
        userCount--;
    }

    public void authenticate(String username, String password) throws UserException {
        if (username == null || password == null) {
            throw new AuthenticationException("Невірне ім’я користувача або пароль.");
        }

        int idx = findIndexByUsername(username);
        if (idx == -1) {
            throw new AuthenticationException("Невірне ім’я користувача або пароль.");
        }

        if (!password.equals(passwords[idx])) {
            throw new AuthenticationException("Невірне ім’я користувача або пароль.");
        }
    }

    public void addForbiddenPassword(String password) throws UserException {
        if (password == null) {
            throw new InvalidPasswordException("Пароль не може бути порожнім.");
        }
        if (password.indexOf(' ') != -1) {
            throw new InvalidPasswordException("Заборонений пароль не може містити пробіли.");
        }
        forbidden.add(password);
    }

    public void printUsers() {
        System.out.println("Користувачі (" + userCount + "):");
        for (int i = 0; i < MAX_USERS; i++) {
            if (usernames[i] != null) {
                System.out.println("- [" + i + "] " + usernames[i]);
            }
        }
    }

    private int findFreeSlot() {
        for (int i = 0; i < MAX_USERS; i++) {
            if (usernames[i] == null) {
                return i;
            }
        }
        return -1;
    }

    private int findIndexByUsername(String username) {
        for (int i = 0; i < MAX_USERS; i++) {
            if (usernames[i] != null && usernames[i].equals(username)) {
                return i;
            }
        }
        return -1;
    }
}

