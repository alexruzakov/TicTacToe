import java.util.Scanner;

public class Main
{
    static void main()
    {
        System.out.println("** WELCOME TO TIC-TAC-TOE GAME! **\n");

        Scanner scanner = new Scanner(System.in);

        Game game = new Game();
        game.start(scanner);
    }
}
