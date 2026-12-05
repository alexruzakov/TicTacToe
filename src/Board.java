public class Board
{
    private int[][] board;

    public Board()
    {
        board = new int[3][3];
    }

    public boolean fieldAvailable(int row, int col)
    {
        if (row > 2 || row < 0 || col > 2 || col < 0)
            return false;

        return board[row][col] == 0;
    }


}
