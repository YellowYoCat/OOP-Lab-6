/**
 * @author jjohnson
 * @createdOn 2/10/2023 at 2:01 PM
 * @projectName Lab6
 * @packageName edu.neumont.csc150.models;
 */
package edu.neumont.csc150.models;

import edu.neumont.csc150.models.enums.ChipColor;

public class Board {


   public static final int BOARD_ROWS = 6;

   public static final int COLUMNS = 7;

   public static final int MAX_PLACEABLE_CHIPS = BOARD_ROWS * COLUMNS;

   private int chipCount = 0;

   private PlacedChip[][] board = new PlacedChip[BOARD_ROWS][COLUMNS];

   ChipColor[][] b = new ChipColor[BOARD_ROWS][COLUMNS];

   public Board(){

   }

   public PlacedChip[][] getBoard(){
       return board;
   }


   public void resetTheBorad(){
       for (int row = 0; row < BOARD_ROWS; row++) {
           for (int col = 0; col < COLUMNS; col++) {
               b[row][col] = ChipColor.NONE;
           }
       }
   }

   public char placeChip(int column, PlacedChip chipColor){
       column = column - 1;
       int r = -1;
       for (int row = BOARD_ROWS; row > 0; row--) {
           r = row;
           if (board[row][column] == null){
               board[row][column] = chipColor;
               break;
           }

       }
       //check for full column
       // return type (boolean, String, int, PlaceChip)

       // on success, increment chiCount
       return 0;
   }


   public boolean checkForWin(PlacedChip placedChip){
       // horizontal, vertical , diag left, diag right

       boolean columnWin = checkForColumnWin(placedChip);
       boolean rowWin = checkForRowWin(placedChip);
       boolean rightWin = checkForDiagRightWin(placedChip);
       boolean leftWin = checkForDiagLeftWin(placedChip);
       return false;
   }

   public boolean checkForTie(){
       return MAX_PLACEABLE_CHIPS == chipCount;
   }


   private boolean checkForColumnWin(PlacedChip placedChip){
       int count = 0;
       for (int row = 0; row < BOARD_ROWS; row++) {
           int col = placedChip.getColumn();
           PlacedChip pc = board[row][col];
           if (pc != null && pc.getColor() == placedChip.getColor()){
               count++;
           }else {
               count = 0;
           }if (count == 4){
               return true;
           }
       }
       return false;
   }

   private boolean checkForRowWin(PlacedChip placedChip){
        int count = 0;
       for (int col = 0; col < COLUMNS; col++) {
           int row = placedChip.getRow();
           PlacedChip pc = board[row][col];
          if (pc != null && pc.getColor() == placedChip.getColor()){
              count++;
          }else {
              count = 0;
          } if(count == 4) {
              return true;
           }
       }
       return false; //or return count > 4;
   }

   private boolean checkForDiagRightWin(PlacedChip placedChip){
       int count = 0;
       int row = placedChip.getRow();
       int col = placedChip.getColumn();

       while (row != 5 && col != 5){
           col--;
           row--;

       }
        while(row != BOARD_ROWS + 1 || col != COLUMNS +1){
            PlacedChip pc =board[row][col];
            if(pc != null && pc.getColor() == placedChip.getColor()){
                count++;
            }else {
                count = 0;
            }
            if (count == 4){
                return true;
            }

            col--;
            row--;

        }
       return false;
   }

   public boolean checkForDiagLeftWin(PlacedChip placedChip){
       int row = placedChip.getRow();
       int col = placedChip.getColumn();
       //get to parent top left corner
      while (row != 0 && col != 0){
          col--;
          row --;
      }
       //check diaginal down right
       int consecutiveCount = 0;
      while (row != BOARD_ROWS - 1 || col != COLUMNS -1){
          PlacedChip pc = board[row][col];
          if (pc != null && pc.getColor() == placedChip.getColor()){
              consecutiveCount++;
          }else {
              consecutiveCount = 0;
          }
          if (consecutiveCount == 4){
              return true;
          }




          col++;
          row++;
      }

       return false;
   }

}
