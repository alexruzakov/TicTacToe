public class Board
{
    private int[][] board;

    public Board()
    {
        board = new int[3][3];
    }

    public boolean fieldAvailable(int row, int col)
    {
        return board[row][col] == 0;
    }
}
