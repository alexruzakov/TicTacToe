import java.util.Scanner;

public class Game
{
    public void start(Scanner scanner)
    {
        GameMode gameMode = ConsoleUI.choosePlayingMode(scanner);

        Board board = new Board();

        PlayingStrategy player1;
        PlayingStrategy player2;

        switch (gameMode)
        {
            case FRIEND -> {
                player1 = new HumanStrategy(1);
                player2 = new HumanStrategy(2);

                Move move1, move2;

                player1.chooseMove(scanner, board);
            }
            case BOT -> {

            }
        }
    }
}
