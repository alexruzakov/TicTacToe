import java.util.Scanner;

public interface PlayingStrategy {
    public Move chooseMove(Scanner scanner, Board board);
}
