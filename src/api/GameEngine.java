package api;

import boards.TicTacToeBoard;
import gamestate.Board;
import gamestate.GameResult;
import gamestate.Move;
import gamestate.Player;

/**
 * @author @pragadeesh.k
 */
public class GameEngine {

    public static void main(String[] args) {

    }

    public Board start(String type) {
       if(type.equals("TicTacToe")) {
           return new TicTacToeBoard();
       } else {
           throw new IllegalArgumentException("Invalid type");
       }
    }

    public void move(Board board, Player player, Move move) {
        if(board instanceof TicTacToeBoard){
            TicTacToeBoard board1 = (TicTacToeBoard) board;
            board1.setCell(move.getCell(),player.symbol());
        } else {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    public GameResult isComplete(Board board) {
        if(board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;
            String firstCharacter = "-";
            boolean rowComplete = true;
            //Row
            for (int i =0; i< 3;i++) {
                rowComplete = true;
                firstCharacter = board1.getCell(i,0);
                for (int j =1; j< 3;j++) {
                    if (!board1.getCell(i,j).equals(firstCharacter)) {
                        rowComplete = false;
                        break;
                    }
                }
                if (rowComplete) {
                    break;
                }
            }

            if (rowComplete) {
                return new GameResult(true, firstCharacter);
            }

            //column
            boolean colComplete = true;
            for (int i =0; i< 3;i++) {
                colComplete = true;
                firstCharacter = board1.getCell(0,i);
                for (int j =1; j< 3;j++) {
                    if (!board1.getCell(j,i).equals(firstCharacter)) {
                        colComplete = false;
                        break;
                    }
                }
            }

            if (colComplete) {
                return new GameResult(true, firstCharacter);
            }

            // x=y diagonal
            boolean diagComplete = true;
            for (int i =0; i< 3;i++) {
                diagComplete = true;
                firstCharacter = board1.getCell(0,0);
                if (!board1.getCell(i,i).equals(firstCharacter)) {
                    diagComplete = false;
                    break;
                }
            }

            if (diagComplete) {
                return new GameResult(true, firstCharacter);
            }

            // reveres diagonal
            boolean revDiagComplete = true;
            for (int i =0; i< 3;i++) {
                revDiagComplete = true;
                firstCharacter = board1.getCell(0,2);
                if (!board1.getCell(i,2-i).equals(firstCharacter)) {
                    revDiagComplete = false;
                    break;
                }
            }

            if (revDiagComplete) {
                return new GameResult(true, firstCharacter);
            }

            int counter = 0;
            for (int i =0; i< 3;i++) {
                for (int j =0; j< 3;j++) {
                    if (board1.getCell(i,j) != null) {
                        counter++;
                    }
                }
            }
            if (counter == 9) {
                return new GameResult(true, "-");
            } else {
                return new GameResult(false, "-");
            }
        }
        else {
            return new GameResult(false, "-");
        }
    }
}

