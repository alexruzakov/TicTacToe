public class Board
{
    private int[][] board;

    public Board()
    {
        board = new int[3][3];
    }

    public boolean fieldAvailable(Move move)
    {
        if (move.row() > 2 || move.row() < 0 || move.col() > 2 || move.col() < 0)
            return false;

        return board[move.row()][move.col()] == 0;
    }

    public void addSymbol(Move move, int symbol)
    {
        board[move.row()][move.col()] = symbol;
    }

    public int winner()
    {
        if (board[0][0] == 1 && board[0][1] == 1 && board[0][2] == 1 ||
                board[1][0] == 1 && board[1][1] == 1 && board[1][2] == 1 ||
                board[2][0] == 1 && board[2][1] == 1 && board[2][2] == 1 ||

                board[0][0] == 1 && board[1][0] == 1 && board[2][0] == 1 ||
                board[0][1] == 1 && board[1][1] == 1 && board[2][1] == 1 ||
                board[0][2] == 1 && board[1][2] == 1 && board[2][2] == 1 ||

                board[0][0] == 1 && board[1][1] == 1 && board[2][2] == 1 ||
                board[0][2] == 1 && board[1][1] == 1 && board[2][0] == 1)
            return 1;
        else if (board[0][0] == 2 && board[0][1] == 2 && board[0][2] == 2 ||
                board[1][0] == 2 && board[1][1] == 2 && board[1][2] == 2 ||
                board[2][0] == 2 && board[2][1] == 2 && board[2][2] == 2 ||

                board[0][0] == 2 && board[1][0] == 2 && board[2][0] == 2 ||
                board[0][1] == 2 && board[1][1] == 2 && board[2][1] == 2 ||
                board[0][2] == 2 && board[1][2] == 2 && board[2][2] == 2 ||

                board[0][0] == 2 && board[1][1] == 2 && board[2][2] == 2 ||
                board[0][2] == 2 && board[1][1] == 2 && board[2][0] == 2)
            return 2;
        else if (theEntireFieldIsFilledIn(board))
            return -1;
        else return 0;
    }

    @Override
    public String toString()
    {
        StringBuilder stringBuilder = new StringBuilder();

        for (int[] ints : board)
        {
            boolean isFirst = true;

            for (int anInt : ints) {
                if (isFirst)
                {
                    isFirst = false;

                    stringBuilder.append(turnANumberIntoAGameCharacter(anInt));
                }
                else
                {
                    stringBuilder.append("|").append(turnANumberIntoAGameCharacter(anInt));
                }
            }
            stringBuilder.append("\n");
        }

        return stringBuilder.toString();
    }

    private String turnANumberIntoAGameCharacter(int num)
    {
        if (num == 1)
            return "X";
        else if (num == 2)
            return "0";
        else
            return "_";
    }

    private boolean theEntireFieldIsFilledIn(int[][] board)
    {
        for (int[] ints : board)
        {
            for (int anInt : ints)
                if (anInt == 0)
                    return false;
        }
        return true;
    }
}
