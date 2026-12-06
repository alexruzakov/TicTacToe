import java.util.Scanner;

public class HumanStrategy implements PlayingStrategy
{
    @Override
    public Move chooseMove(Board board, Scanner scanner)
    {
        return ConsoleUI.makeFinalMove(board, scanner);
    }
}
