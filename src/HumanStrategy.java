import java.util.Scanner;

public class HumanStrategy implements PlayingStrategy
{
    public Move chooseMove(Scanner scanner)
    {
        return ConsoleUI.makeFinalMove(scanner);
    }
}
