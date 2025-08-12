public class WrongLoginException extends RuntimeException {
    private String message = "Неверный логин.";

    public String getMessage() {
        return message;
    }

    public WrongLoginException() {
    }
}
