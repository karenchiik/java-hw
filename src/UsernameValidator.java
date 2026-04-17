public final class UsernameValidator {
    private UsernameValidator() {
    }

    public static void validate(String username) throws UserException {
        if (username == null) {
            throw new InvalidUsernameException("Ім’я користувача не задано.");
        }
        if (username.length() < 5) {
            throw new InvalidUsernameException("Ім’я користувача має містити не менше 5 символів.");
        }
        if (username.indexOf(' ') != -1) {
            throw new InvalidUsernameException("Ім’я користувача не має містити пробіли.");
        }
    }
}

