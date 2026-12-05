import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void xWinsHorizontally()
    {
        Board board = new Board();

        board.addSymbol(new Move(1, 0), 1);
        board.addSymbol(new Move(2, 1), 2);
        board.addSymbol(new Move(1, 1), 1);
        board.addSymbol(new Move(1, 2), 1);

        assertEquals(1, board.winner());
    }

    @Test
    void xWinsDiagonally()
    {
        Board board = new Board();

        board.addSymbol(new Move(0, 1), 2);
        board.addSymbol(new Move(2, 1), 2);
        board.addSymbol(new Move(0, 2), 1);
        board.addSymbol(new Move(1, 1), 1);
        board.addSymbol(new Move(2, 2), 2);
        board.addSymbol(new Move(2, 0), 1);

        assertEquals(1, board.winner());
    }

    @Test
    void oWinsVertically()
    {
        Board board = new Board();

        board.addSymbol(new Move(0, 1), 1);
        board.addSymbol(new Move(0, 2), 2);
        board.addSymbol(new Move(1, 0), 1);
        board.addSymbol(new Move(1, 2), 2);
        board.addSymbol(new Move(2, 0), 1);
        board.addSymbol(new Move(2, 2), 2);

        assertEquals(2, board.winner());
    }

    @Test
    void gameIsDraw()
    {
        Board board = new Board();

        board.addSymbol(new Move(0, 1), 2);
        board.addSymbol(new Move(0, 2), 1);
        board.addSymbol(new Move(1, 0), 2);
        board.addSymbol(new Move(1, 2), 1);
        board.addSymbol(new Move(2, 0), 1);
        board.addSymbol(new Move(2, 2), 2);
        board.addSymbol(new Move(1, 1), 2);
        board.addSymbol(new Move(2, 1), 1);
        board.addSymbol(new Move(0, 0), 1);

        assertEquals(-1, board.winner());
    }

    @Test
    void gameContinues()
    {
        Board board = new Board();

        board.addSymbol(new Move(0, 0), 1);
        board.addSymbol(new Move(1, 1), 2);
        board.addSymbol(new Move(2, 2), 1);

        assertEquals(0, board.winner());
    }
}