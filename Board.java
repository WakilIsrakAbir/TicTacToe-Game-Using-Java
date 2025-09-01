public class Board {
///    'O'/'X'
    ///  "O" , "X"
    public char [][]board;
    Board() {
        board = new char[3][3];
        /// Initialize the board
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                board[i][j] = '.';
            }
        }
    }

    public void printBoard() {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    public int getcellData(int x, int y)
    {
        return board[x][y];
    }

    public void setMove(int x, int y, char move)
    {
        board[x][y] = move;
        return;
    }



    public boolean hasWinner() {
        // Check for a winner
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != '.' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return true;
            }
        }

        // Check for a winner
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != '.' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                return true;
            }
        }

        // Check diagonals for a winner
        if (board[0][0] != '.' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return true;
        }
        if (board[0][2] != '.' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return true;
        }

        // No winner
        return false;
    }





///    board.getcellData(currentPlayer.x,currentPlayer.y)
}
