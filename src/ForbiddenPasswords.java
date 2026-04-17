public class ForbiddenPasswords {
    private static final int MAX_FORBIDDEN = 100;
    private final String[] forbidden = new String[MAX_FORBIDDEN];
    private int count = 0;

    public void addInitial(String s) {
        if (s == null || s.length() == 0) {
            return;
        }
        if (count < MAX_FORBIDDEN) {
            forbidden[count++] = s.toLowerCase();
        }
    }

    public void add(String s) throws UserException {
        if (s == null || s.length() == 0) {
            throw new InvalidPasswordException("Заборонений пароль не може бути порожнім.");
        }

        String lower = s.toLowerCase();
        if (contains(lower)) {
            throw new InvalidPasswordException("Такий пароль вже є в списку заборонених.");
        }

        if (count >= MAX_FORBIDDEN) {
            throw new InvalidPasswordException("Список заборонених паролів переповнений.");
        }

        forbidden[count++] = lower;
    }

    public boolean contains(String password) {
        if (password == null) {
            return false;
        }
        String lower = password.toLowerCase();
        for (int i = 0; i < count; i++) {
            if (forbidden[i] != null && forbidden[i].equals(lower)) {
                return true;
            }
        }
        return false;
    }
}

