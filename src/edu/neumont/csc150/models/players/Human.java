/**
 * @author jjohnson
 * @createdOn 2/10/2023 at 2:10 PM
 * @projectName Lab6
 * @packageName edu.neumont.csc150.models.players;
 */
package edu.neumont.csc150.models.players;

import edu.neumont.csc150.models.Board;
import edu.neumont.csc150.models.PlacedChip;
import edu.neumont.csc150.models.enums.ChipColor;
import edu.neumont.csc150.models.enums.PlayerType;
import edu.neumont.csc150.views.Console;
import edu.neumont.csc150.views.GameUi;

import java.util.Random;
import java.util.Scanner;

public class Human extends Player {
    private static final int ROW = 6;
    private static final int COL = 7;
    private static char[][] board = new char[ROW][COL];
    private static char currentHumanPlayer;
    private static PlacedChip chip = new PlacedChip(ChipColor.Y, ROW,COL);
    private static Board b = new Board();
    //JOHN
    private PlayerType type;

    public static void main(){
        initializeTheBoard();

        while (true){
            GameUi.diplayBoard(b);

            int col = getHumanPlayerInput();

            if (playerPlacesChip(col,chip)){

                if (b.checkForWin(chip)){
                    GameUi.diplayBoard(b);
                    Console.writeLn("Player " + currentHumanPlayer + "wins!");
                    break;


                }
                if (b.checkForTie()){
                    GameUi.diplayBoard(b);
                    Console.writeLn("It's a tie!");
                    break;
                }
            } else {
                Console.writeLn(" Colum " + (col + 1) + " is full");
            }
        }
    }

    public Human(){
        type = PlayerType.HUMAN;
    }



    private int humanTurn() {
        Scanner scanner = new Scanner(System.in);
        int col;

        while (true){
            Console.getIntInput(" Player " + PlayerType.HUMAN + ", choose a column (1-7): ");
            col = scanner.nextInt() - 1;

            if (col < 0 || col >= COL ){
                Console.writeLn("Invalid option, try again");
            }else {
                break;
            }
        }
        return col;

    }





    private static void initializeTheBoard(){
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                board[row][col] = '-';
            }
        }
    }

    private static int getHumanPlayerInput(){
        Scanner scanner = new Scanner(System.in);
        int col;
        while (true) {
            Console.writeLn("Player " + currentHumanPlayer +" choose column (1-7): ");
            col = scanner.nextInt() - 1;

            if (col < 0 || col >= COL){
                Console.writeLn("invalid option, pick a different number");
            }else {
                break;
            }
        }
        return col;
    }


    private static boolean playerPlacesChip(int col, PlacedChip placedChip){
        for (int row = ROW; row >= 0 ; row--) {
            //if (board[row][col] == placedChip.getColumn() ){
//                board[row][col] = currentHumanPlayer;
                return true;
            //}
        }
        return false;
    }

}
