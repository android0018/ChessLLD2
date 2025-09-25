package MoveStrategy;

import Entities.Board;
import Entities.Cell;

public class RookStrategy extends PieceStrategy{
    @Override
    public boolean validMove(Cell startPos, Cell endPos, Board board){
        int startCol=startPos.getCol();
        int endCol=endPos.getCol();
        int startRow=startPos.getRow();
        int endRow=endPos.getRow();
        if(!freePath(startPos, endPos, board)){
            return false;
        }
        if(startCol!=endCol && startRow!=endRow){
            return false;
        }
        return true;
    }
}
