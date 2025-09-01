//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import  java.util.*;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome");
        ///  A player has the following attributes:
        ///  Name
        ///  Age
        ///  Gender
        /// Contact
        String name;
        int age;
        char gender;
        String contact;

        TicTacToePlayer Shimul = new TicTacToePlayer("Shimul",30,'M',"999",'O');
        TicTacToePlayer Asif = new TicTacToePlayer("Asif",16,'M',"012344",'O');



        Game game = new Game(Shimul, Asif);
        //game.GameInfo();
        game.Play();


    }

}