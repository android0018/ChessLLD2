package MoveStrategy;

import Entities.Board;
import Entities.Cell;

public abstract class PieceStrategy {
    public abstract boolean validMove(Cell startPos, Cell finalPos, Board board);
    public boolean freePath(Cell startPos, Cell finalPos, Board board){
        int stepcol=Integer.compare(finalPos.getCol(),startPos.getCol());
        int steprow=Integer.compare(finalPos.getRow(),startPos.getRow());
        int startrow=startPos.getRow()+steprow;
        int startcol=startPos.getCol()+stepcol;
        while(startrow!=finalPos.getRow()||startcol!=finalPos.getCol()){
            if(board.getCell(startrow,startcol).getPiece()!=null){
                return false;
            }
            startrow+=steprow;
            startcol+=stepcol;
        }
        return true;
    }
    public boolean canMove(Cell startPos, Cell finalPos, Board board){
        int check1=(startPos.getPiece().isBlack())?1:0;
        int check2=(finalPos.getPiece().isBlack())?1:0;
        if(check1==check2){
            return false;
        }
        return true;
    }

}
