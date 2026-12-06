import java.util.Scanner;
import java.util.Random;

public class Game
{
    public void start(Scanner scanner)
    {
        GameMode gameMode = ConsoleUI.choosePlayingMode(scanner);

        Board board = new Board();

        switch (gameMode)
        {
            case FRIEND -> {
                Random r = new Random();

                int firstPlayer = r.nextInt(2);

                if (firstPlayer == 0)
                    firstPlayer1Game(board, scanner);
                else
                    firstPlayer2Game(board, scanner);
            }
            case BOT -> {

            }
        }
    }

    private void firstPlayer1Game(Board board, Scanner scanner)
    {
        ConsoleUI.announcementByTheFirstPlayer1();

        PlayingStrategy strategy1 = new HumanStrategy();
        PlayingStrategy strategy2 = new HumanStrategy();

        Player player1 = new Player(1, strategy1);
        Player player2 = new Player(2, strategy2);

        Move move1, move2;

        while (board.winner() == 0)
        {
            ConsoleUI.printTheGameBoard(board);

            System.out.println("PLAYER 1's TURN:");

            move1 = player1.strategy().chooseMove(board, scanner);
            board.addSymbol(move1, player1.symbol());

            if (board.winner() != 0)
                break;

            ConsoleUI.printTheGameBoard(board);

            System.out.println("PLAYER 2's TURN:");

            move2 = player2.strategy().chooseMove(board, scanner);
            board.addSymbol(move2, player2.symbol());
        }

        ConsoleUI.printTheGameBoard(board);

        switch (board.winner())
        {
            case -1 -> ConsoleUI.drawMessage();
            case 1 -> ConsoleUI.player1WinsMessage();
            case 2 -> ConsoleUI.player2WinsMessage();
        }
    }

    private void firstPlayer2Game(Board board, Scanner scanner)
    {
        ConsoleUI.announcementByTheFirstPlayer2();

        PlayingStrategy strategy1 = new HumanStrategy();
        PlayingStrategy strategy2 = new HumanStrategy();

        Player player1 = new Player(2, strategy1);
        Player player2 = new Player(1, strategy2);

        Move move1, move2;

        while (board.winner() == 0)
        {
            ConsoleUI.printTheGameBoard(board);

            System.out.println("PLAYER 2's TURN:");

            move2 = player2.strategy().chooseMove(board, scanner);
            board.addSymbol(move2, player2.symbol());

            if (board.winner() != 0)
                break;

            ConsoleUI.printTheGameBoard(board);

            System.out.println("PLAYER 1's TURN:");

            move1 = player1.strategy().chooseMove(board, scanner);
            board.addSymbol(move1, player1.symbol());
        }

        ConsoleUI.printTheGameBoard(board);

        switch (board.winner())
        {
            case -1 -> ConsoleUI.drawMessage();
            case 1 -> ConsoleUI.player2WinsMessage();
            case 2 -> ConsoleUI.player1WinsMessage();
        }
    }
}
