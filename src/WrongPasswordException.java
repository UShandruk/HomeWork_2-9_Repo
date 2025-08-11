public class WrongPasswordException extends RuntimeException {
    private String message = "Неверный пароль.";

    public String getMessage() {
        return message;
    }

    public WrongPasswordException() {
    }
}
