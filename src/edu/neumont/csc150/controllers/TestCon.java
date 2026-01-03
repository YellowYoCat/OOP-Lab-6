/**
 * @author jjohnson
 * @createdOn 2/13/2023 at 2:38 PM
 * @projectName Lab6
 * @packageName edu.neumont.csc150.controllers;
 */
package edu.neumont.csc150.controllers;

import edu.neumont.csc150.models.Board;
import edu.neumont.csc150.models.PlacedChip;
import edu.neumont.csc150.models.enums.ChipColor;

public class TestCon {
    private Board board = new Board();
    public void run(){
        PlacedChip[][] b = board.getBoard();
        b[2][3] = new PlacedChip(ChipColor.R,2,3);
        b[3][4] = new PlacedChip(ChipColor.R,3,4);
        b[1][2] = new PlacedChip(ChipColor.R,1,2);
        PlacedChip pc = new PlacedChip(ChipColor.Y,2,5);
        b[2][5] = pc;

        board.checkForDiagLeftWin(pc);
        boolean win = board.checkForDiagLeftWin(pc);
        System.out.println("Win?" + win);

    }



}
