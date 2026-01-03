/**
 * @author jjohnson
 * @createdOn 2/10/2023 at 2:11 PM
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


public class Computer extends Player{
    private static final int ROW = 6;
    private static final int COL = 7;
    private static char[][] board = new char[ROW][COL];
    private static char currentComputerPlayer;
    private static PlacedChip chip = new PlacedChip(ChipColor.Y, ROW,COL);
    private static Board b = new Board();
    private static char currentHumanPlayer;
    private static Random random = new Random();

    private PlayerType type;


    public static void main(){
        initializeTheBoard();

        if (random.nextBoolean()){
            Console.writeLn("you go First");
            humanCanmakeAMove(chip);
        }else {
            Console.writeLn(" Computer goes first");
            theComputercanMakeAMove();
        }
        while (true){
            GameUi.diplayBoard(b);

            humanCanmakeAMove(chip);

            if (b.checkForWin(chip)){
                GameUi.diplayBoard(b);
                Console.writeLn(" You win!");
                break;
            }

            if (b.checkForTie()){
                GameUi.diplayBoard(b);
                Console.writeLn("Tie");
                break;
            }

            theComputercanMakeAMove();

            if (b.checkForWin(chip)){
                GameUi.diplayBoard(b);
                Console.writeLn("Computer wins!");
                break;
            }

            if (b.checkForTie()){
                GameUi.diplayBoard(b);
                Console.writeLn("Tie");
                break;
            }

        }

    }


    public Computer(){
        type = PlayerType.COMPUTER;
    }

    private int computerTurn(){
        Random random = new Random();
        int AIBitch = random.nextInt(7);
        return AIBitch;
    }

    private static int theComputercanMakeAMove(){
        int col = random.nextInt(COL);

        while (board[0][col] != '-'){
            col = random.nextInt(COL);
        }
        return col;
    }

    private static PlacedChip humanCanmakeAMove(PlacedChip chip){
        Scanner scanner = new Scanner(System.in);
        int col;
        do {
            Console.writeLn("Enter column (1-7): ");
            col = scanner.nextInt() - 1;
        }while (col < 0 || col >= COL || board[0][col] != '-');
        placessssAChip(col, b.placeChip(col, Computer.chip));
        return chip;
    }

    private static void initializeTheBoard(){
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                board[row][col] = '-';
            }
        }
    }

    private static int GetAiInput(){
        int col = random.nextInt(COL);

        while (board[0][COL] != '-') {
            col = random.nextInt(COL);
        }
        return col;
    }


    private static void placessssAChip(int col, char player){
        for (int row = ROW; row >= 0 ; row--) {
            if (board[row][col] == chip.getColumn()){
                board[row][col] = player;
                break;
            }
        }
    }




}
