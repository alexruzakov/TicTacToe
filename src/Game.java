import java.util.Scanner;

public class Game
{
    public void start(Scanner scanner)
    {
        GameMode gameMode = ConsoleUI.choosePlayingMode(scanner);

        PlayingStrategy player1;
        PlayingStrategy player2;

        switch (gameMode)
        {
            case FRIEND -> {
                player1 = new HumanStrategy();
                player2 = new HumanStrategy();

                player1.chooseMove(scanner);
            }
        }
    }
}
