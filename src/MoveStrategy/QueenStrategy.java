package MoveStrategy;

import Entities.Board;
import Entities.Cell;

public class QueenStrategy extends PieceStrategy{
    private RookStrategy rookStrategy=new RookStrategy();
    private BishopStrategy bishopStrategy=new BishopStrategy();
    @Override
    public boolean validMove(Cell startPos, Cell endPos, Board board){
        if(!freePath(startPos, endPos, board)){
            return false;
        }
        if(rookStrategy.validMove(startPos, endPos, board)|| bishopStrategy.validMove(startPos, endPos, board)){
            return true;
        }
        return false;
    }
}
