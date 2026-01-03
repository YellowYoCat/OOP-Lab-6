/**
 * @author jjohnson
 * @createdOn 2/10/2023 at 1:54 PM
 * @projectName Lab6
 * @packageName edu.neumont.csc150.controllers;
 */
package edu.neumont.csc150.controllers;

import edu.neumont.csc150.models.Board;
import edu.neumont.csc150.models.players.Human;
import edu.neumont.csc150.models.players.Player;
import edu.neumont.csc150.views.GameUi;

public class GameController {
    private Board gameBoard;
    private Player[] players = new Player[2];

    public GameController(){
        gameBoard = new Board();
    }
    public void run(){
        GameUi.diplayBoard(gameBoard);
        int selection = GameUi.displayMainMenu();
        switch (selection){
            case 1:
                startHumanVsHuman();
                break;
            case 2:
                startHumanVsComputer();
                break;
            case 3:
                startComputerVsComputer();
                break;
            default: //exit
                break;
        }
    }

    private void startHumanVsHuman() {

        //add to array
        startGame();
    }

    private void startHumanVsComputer() {

        startGame();
    }

    private void startComputerVsComputer() {
        startGame();
    }

    private void startGame(){
        boolean haveAWinner = false;
        boolean isTied = false;
        do{
            GameUi.diplayBoard(gameBoard);
            //get player move
            // check for win/ties
            // handle if column is full
            // change turns

        }while (!haveAWinner || !isTied);
    }

    private void takeTurn(){

    }

    private void changeTurn(){

    }






}
