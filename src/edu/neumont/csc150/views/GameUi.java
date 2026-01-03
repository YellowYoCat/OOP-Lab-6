/**
 * @author jjohnson
 * @createdOn 2/10/2023 at 1:55 PM
 * @projectName Lab6
 * @packageName edu.neumont.csc150.views;
 */
package edu.neumont.csc150.views;

import edu.neumont.csc150.models.AiVsAi;
import edu.neumont.csc150.models.Board;
import edu.neumont.csc150.models.PlacedChip;
import edu.neumont.csc150.models.enums.ChipColor;
import edu.neumont.csc150.models.players.Computer;
import edu.neumont.csc150.models.players.Human;

import java.io.IOException;

public class GameUi {


    public static int displayMainMenu(){
        return Console.getIntInput("""
                1. Human vs Human
                2. Human ve Computer
                3. Computer vs Computer
                4. Exit
                """, 1, 4, Console.TextColor.BLUE);

    }

    public static void diplayBoard(Board board){
        PlacedChip[][] bArray = board.getBoard();
        bArray[0][0] = new PlacedChip(ChipColor.R, 0, 0);
        for (int row = 0; row < bArray.length; row++) {
            Console.write("|", Console.TextColor.CYAN);
            for (int col = 0; col < bArray[row].length; col++) {
                // left space
                System.out.print(" ");
                //chip
                if (bArray[row][col] == null){
                    System.out.print(" ");
                }else {
                    System.out.print(getPlayerchipSymbol(bArray[row][col].getColor()));
                }
                // right space
                System.out.print(" ");
                // pipe
                Console.write("|", Console.TextColor.CYAN);
            }
            System.out.println();
            Console.writeLn("-".repeat(4*Board.COLUMNS + 1), Console.TextColor.CYAN);
        }

        for (int i = 0; i < Board.COLUMNS; i++) {
            Console.write("  " + (i + 1) + " ", Console.TextColor.YELLOW);
        }
        System.out.println();
    }

    private static String getPlayerchipSymbol(ChipColor chipColor){
        switch (chipColor){
            case R:
                return Console.getStringWithColor("\ud83d\udd34", Console.TextColor.RED);
            default:
                return Console.getStringWithColor("\ud83d\udd34", Console.TextColor.YELLOW);
        }
    }

    public void main(){
        int selection = -1;

        do {
            selection = displayMainMenu();
            if (selection == 1){
                Human.main();
            } else if (selection == 2) {
                Computer.main();
            }else if (selection == 3){
                AiVsAi.main();
            }

        }while (selection < 4);
    }









}
