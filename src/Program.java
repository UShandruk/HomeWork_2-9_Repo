import java.util.regex.Pattern;

public class Program {
    private static String confirmPassword = "Test123Pass";

    public static void Login(String login, String password)
    {
        try {
            if(login.length() > 20 || !Pattern.matches("[a-zA-Z_0-9]*", login))
            {
                throw new WrongLoginException();
            }
            if(!Pattern.matches("[a-zA-Z_0-9]*", password))
            {
                throw new WrongPasswordException();
            }
        }
        catch (WrongLoginException e)
        {
            System.out.println(e.getMessage());
        }
        catch (WrongPasswordException e)
        {
            System.out.println(e.getMessage());
        }
        finally
        {
            System.out.println("Выполнено штатное завершение программы.");
            System.out.println();
        }
    }
}
