import java.util.Scanner;

public class ConsoleUI
{
    public static GameMode choosePlayingMode(Scanner scanner)
    {
        System.out.print("Please choose playing mode:\n" +
                "'h' for playing with friend\n" +
                "'b' for playing with bot: ");

        String input = scanner.next();

        while (!input.equalsIgnoreCase("h") && !input.equalsIgnoreCase("b"))
        {
            System.out.print("Please enter one of the following characters: h, b: ");

            input = scanner.next();
        }

        scanner.nextLine();

        if (input.equalsIgnoreCase("h"))
            return GameMode.FRIEND;

        return GameMode.BOT;
    }

    private static boolean isNumber(String str)
    {
        try
        {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e)
        {
            return false;
        }
    }

    private static Move makeMove(Scanner scanner)
    {
        int row, col;

        while (true)
        {
            if (scanner.hasNext())
            {
                String line = scanner.nextLine();

                String[] substrings = line.trim().split("\\s+");

                if (substrings.length == 2 && isNumber(substrings[0]) && isNumber(substrings[1]))
                {
                    row = Integer.parseInt(substrings[0]);
                    col = Integer.parseInt(substrings[1]);

                    break;
                }

                System.out.print("The input does not meet the conditions. Try again: ");
            }
        }

        return new Move(row, col);
    }

    public static Move makeFinalMove(Scanner scanner, Board board)
    {
        System.out.print("\nSelect a field in the form of row and column coordinates separated by a space (numbering starts at zero): ");

        Move move = makeMove(scanner);

        while (!board.fieldAvailable(move.row(), move.col()))
        {
            System.out.print("One or both coordinates are outside the range from 0 to 2. Or this field is already taken. Try again: ");

            move = makeMove(scanner);
        }

        return move;
    }

    public static void announcementByTheFirstPlayer1()
    {
        System.out.println("Starting a game begins with Player 1's move");
    }

    public static void announcementByTheFirstPlayer2()
    {
        System.out.println("Starting a game begins with Player 2's move");
    }

    public static void printTheGameBoard(Board board)
    {
        System.out.println("Current board: " + board);
    }

    public static void player1WinsMessage()
    {
        System.out.println("PLAYER 1 WINS! CONGRATULATIONS!!!");
    }

    public static void player2WinsMessage()
    {
        System.out.println("PLAYER 2 WINS! CONGRATULATIONS!!!");
    }

    public static void drawMessage()
    {
        System.out.println("DRAW!");
    }
}
