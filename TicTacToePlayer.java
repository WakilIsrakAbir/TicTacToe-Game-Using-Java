import java.util.Scanner;

public class TicTacToePlayer extends Player
    /// Player: Super/Base/Parent
///  TicTacToePlayer: Child / Derived
/// inheritance Player
{
    /// --> Name, age, gender, contact


    public int matchPlayed;
    public int win;
    public int draw;
    public int lost;
    public char Symbol;/// O / X
///
    ///  Default Constructor / Empty
    public int x,y;

    TicTacToePlayer(){}
    ///  TicTacToePlayer("Asif",16,'M',"012344",'O');
    TicTacToePlayer(String name, int age, char gender, String contact, char Symbol)
    {
        ///  Call the parent class
        super(name, age, gender, contact);

        this.Symbol = Symbol;
        super.secret="Do not like to play again";
        matchPlayed = 0;
        win = 0;
        draw = 0;
        lost = 0;
    }

    ///  Get-Set Method
    public String getSecret()
    {return this.secret;}

    public  void setSecret(String secret)
    {
        this.secret = secret;
    }
    public void setSymbol(char ch)
    {
        this.Symbol = ch;
    }

    public void selectMove(){

        System.out.print("Enter The cell number: (x,y): ");
        Scanner scan = new Scanner(System.in);
        this.x = scan.nextInt();
        this.y = scan.nextInt();
    }

    @Override
    public void display()
    {
        super.display();

        System.out.println("Player Statistics : ");
        System.out.println("Match Played: " + matchPlayed);
        System.out.println("Win: " + win);
        System.out.println("Draw: " + draw);
        System.out.println("Lost: " + lost);
        System.out.println("Secret: " + secret);
    }


}
