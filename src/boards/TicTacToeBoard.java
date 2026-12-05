package boards;

import gamestate.Board;
import gamestate.Cell;

/**
 * @author @pragadeesh.k
 */
public class TicTacToeBoard extends Board {
    String cell[][] = new String[3][3];

    public String getCell(int row, int col) {
        return cell[row][col];
    }


    public void setCell(Cell cell, String symbol){
        cells[cell.getCell]
    }

}
