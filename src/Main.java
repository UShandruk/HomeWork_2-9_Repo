//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            Program.Login("LoginTest123_", "TestPass123_");
            Program.Login("Login123TestЫЫЫ", "Test123Pass");
            Program.Login("Login123Test", "Ъъъъъъъъъъъъъъъъъъъъъъъъъъъ");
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