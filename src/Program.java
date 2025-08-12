import java.util.regex.Pattern;

public class Program {
    private static String confirmPassword = "Test123Pass";

    public static void Login(String login, String password)
    {
        if (login.length() > 20 || !Pattern.matches("[a-zA-Z_0-9]*", login))
        {
            throw new WrongLoginException();
        }
        if (!Pattern.matches("[a-zA-Z_0-9]*", password))
        {
            throw new WrongPasswordException();
        }
    }
}
