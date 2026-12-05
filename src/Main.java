import java.util.Scanner;

public class Main
{
    static void main()
    {
        System.out.println("** Welcome to Tic-Tac-Toe Game! **\n");

        Scanner scanner = new Scanner(System.in);

        Game game = new Game();
        game.start(scanner);
    }
}
