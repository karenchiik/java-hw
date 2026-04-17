public final class PasswordValidator {
    private PasswordValidator() {
    }

    public static void validate(String password, ForbiddenPasswords forbidden) throws UserException {
        if (password == null) {
            throw new InvalidPasswordException("Пароль не задано.");
        }
        if (password.length() < 10) {
            throw new InvalidPasswordException("Довжина паролю має бути не менше 10 символів.");
        }
        if (password.indexOf(' ') != -1) {
            throw new InvalidPasswordException("Пароль не має містити пробілів.");
        }
        if (forbidden != null && forbidden.contains(password)) {
            throw new InvalidPasswordException("Пароль є забороненим.");
        }

        int digits = 0;
        int specials = 0;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isLetter(c)) {
                if (!isLatinLetter(c)) {
                    throw new InvalidPasswordException("Пароль має містити лише латинські літери.");
                }
            } else if (Character.isDigit(c)) {
                digits++;
            } else {
                if (!isAllowedSpecial(c)) {
                    throw new InvalidPasswordException("Пароль містить недозволений символ: '" + c + "'.");
                }
                specials++;
            }
        }

        if (specials < 1) {
            throw new InvalidPasswordException("Пароль має містити хоча б 1 спеціальний символ.");
        }
        if (digits < 3) {
            throw new InvalidPasswordException("Пароль має містити хоча б 3 цифри.");
        }
    }

    private static boolean isLatinLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private static boolean isAllowedSpecial(char c) {
        // простий “студентський” набір спецсимволів (без regex)
        String allowed = "!@#$%^&*()-_=+[]{};:,.?/\\|~`'\"<>";
        return allowed.indexOf(c) != -1;
    }
}

