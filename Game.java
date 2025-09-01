
///  A tic tac toe Game is played between two players.
/// Football --> Team 1, Team2
/// Team consists of 11 payers.
///
public class Game {
    ///  We need two playes,
    ///  Player 1
    ///  Player 2
    public TicTacToePlayer Player1, Player2;
    // We need a board
    Board board;

    /// We will initialize these players while creating constructors
    ///  Default Constructor
    Game(){}
    ///  Parameterized Constructor
    Game(TicTacToePlayer p1, TicTacToePlayer p2){
        this.Player1 = p1;
        this.Player2 = p2;
        board = new Board();

    }

    public void Play(){

        ///  Player.setSymbol("X")
        Player1.setSymbol('X');
        Player2.setSymbol('O');

        TicTacToePlayer currentPlayer = new TicTacToePlayer();
        int hasWon = 0;
        for(int i=1;i<=9 && hasWon==0 ;i++)
        {
            if(i%2==1)currentPlayer = Player1;
            else currentPlayer = Player2;

            /// if i is odd, then currentPlayer is player1
            /// otherwise current player is player 2
            /// currentPlayer.selectMove();

            ///
            board.printBoard();


            int validMove = 1;


            while(validMove == 1)
            {

                currentPlayer.selectMove();
                validMove=0;

                if(currentPlayer.x <0 || currentPlayer.x >2 || currentPlayer.y <0 || currentPlayer.y >2 )validMove = 1;
                else
                {
                    ///  Such a cell exists
                    if( board.getcellData(currentPlayer.x,currentPlayer.y)!='.' ) validMove=1;
                }
            }
            board.setMove(currentPlayer.x,currentPlayer.y,currentPlayer.Symbol);






            if (board.hasWinner()) {
                System.out.println("Player " + currentPlayer.name + " has won the game!");
                hasWon = 1;
                currentPlayer.win++;
                if (currentPlayer == Player1) {
                    Player2.lost++;
                } else {
                    Player1.lost++;
                }
                break;
            }
        }

        if (hasWon == 0) {
            System.out.println("The game is a draw!");
            Player1.draw++; // Increment draw for both players
            Player2.draw++;
        }

        board.printBoard();
        GameInfo(); // Display updated player statistics
    }



            ///  board.hasWinner ???
                ///  If yes, current player own the game.
            /// Give message , print bio
            /// update statistics of both players.

            /// GUI && JDBC






    /// Print/Show information about the Game
    /// Player 1 Name, & Stat
    /// Player 2 Name, & Stat

    public void GameInfo()
    {
        System.out.println("======================");
        System.out.println("Information about the players:");
        Player1.display();
        Player2.display();

        System.out.println("======================");
        System.out.println("Current board:");
        board.printBoard();

    }




}
