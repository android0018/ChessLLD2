package MoveStrategy;

import Entities.Board;
import Entities.Cell;

public class KnightStrategy extends PieceStrategy{
    @Override
    public boolean validMove(Cell startPos, Cell endPos, Board board){
        int startCol=startPos.getCol();
        int endCol=endPos.getCol();
        int startRow=startPos.getRow();
        int endRow=endPos.getRow();
        if((Math.abs(startCol-endCol)==1 && Math.abs(startRow-endRow)==2)||(Math.abs(startCol-endCol)==2 && Math.abs(startRow-endRow)==1)){
            return true;
        }
        return false;
    }
}
