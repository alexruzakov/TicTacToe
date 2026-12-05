import java.util.Scanner;

public class HumanStrategy implements PlayingStrategy
{
    int symbol; // 1 for an X, 2 for an O

    public HumanStrategy(int symbol)
    {
        this.symbol = symbol;
    }

    @Override
    public Move chooseMove(Scanner scanner, Board board)
    {
        return ConsoleUI.makeFinalMove(scanner, board);
    }
}
