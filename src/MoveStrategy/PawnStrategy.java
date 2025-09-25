package MoveStrategy;

import Entities.Board;
import Entities.Cell;

public class PawnStrategy extends PieceStrategy{
    @Override
    public boolean validMove(Cell startPos, Cell endPos, Board board){
        int dir=(startPos.getPiece().isBlack())?-1:1;
        int startRow=(startPos.getPiece().isBlack())?6:1;
        if(endPos.getPiece()==null){
            if(startPos.getRow()+2*dir==endPos.getRow() && startPos.getRow()==startRow && startPos.getCol()==endPos.getCol()){
                return true;
            }
            if(startPos.getRow()+dir==endPos.getRow() && Math.abs(startPos.getCol()-endPos.getCol())==0){
                return true;
            }
        }
        else{
            if(startPos.getRow()+dir==endPos.getRow() && Math.abs(startPos.getCol()-endPos.getCol())==1){
                return true;
            }
        }
        return false;
    }
}
