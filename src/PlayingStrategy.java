import java.util.Scanner;

public interface PlayingStrategy {
    public Move chooseMove(Board board, Scanner scanner);
}
