/**
 * @author jjohnson
 * @createdOn 2/17/2023 at 8:18 PM
 * @projectName Lab6
 * @packageName edu.neumont.csc150.models;
 */
package edu.neumont.csc150.models;

import edu.neumont.csc150.models.enums.ChipColor;
import edu.neumont.csc150.views.Console;
import edu.neumont.csc150.views.GameUi;

import java.util.Random;

public class AiVsAi {
    private static final int ROW = 6;
    private static final int COL = 7;
    private static char[][] board = new char[ROW][COL];
    private static Board b = new Board();
    private static PlacedChip chip = new PlacedChip(ChipColor.Y, ROW,COL);
    private static char currentPlayer;
    private static Random r = new Random();

    public static void main(){
        initializeTheBoard();
        currentPlayer = 'O';

        while (true){
            GameUi.diplayBoard(b);
            int col = getAiInput();

            if (placesssstheChip(col)){
                if (b.checkForWin(chip)){
                    Console.writeLn("Player " + currentPlayer + "wins!");
                    break;
                }

                if (b.checkForTie()){
                    GameUi.diplayBoard(b);
                    Console.writeLn("It's a tie!");
                    break;
                }


            }else {
                Console.writeLn(" Colum " + (col + 1) + " is full");
            }


        }


    }

    private static void initializeTheBoard(){
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                board[row][col] = '-';
            }
        }
    }




    private static int getAiInput(){
        int col = r.nextInt(COL);
        while (board[0][col] != '-'){
            col = r.nextInt(COL);
        }
        Console.writeLn("Player " + currentPlayer + "column" + (col + 1));
        return col;
    }


    private static boolean placesssstheChip(int col){
        for (int row = ROW -1; row >= 0 ; row--) {
            if (board[row][col] == chip.getColumn()){
                board[row][col] = currentPlayer;
                return true;
            }
        }
        return false;
    }
}
