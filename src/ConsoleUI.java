import java.util.Scanner;

public class ConsoleUI
{
    public static GameMode choosePlayingMode()
    {
        System.out.print("Please choose playing mode:\n" +
                "'h' for playing with friend\n" +
                "'b' for playing with bot: ");

        Scanner scanner = new Scanner(System.in);

        String input = scanner.next();

        while (!input.equalsIgnoreCase("h") && !input.equalsIgnoreCase("b"))
        {
            System.out.print("Please enter one of the following characters: h, b: ");

            input = scanner.next();
        }

        if (input.equalsIgnoreCase("h"))
            return GameMode.FRIEND;

        return GameMode.BOT;
    }
}
