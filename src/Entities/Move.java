package Entities;

public class Move {
    Cell startPos;
    Cell endPos;
    public Move(Cell startPos, Cell endPos) {
        this.startPos = startPos;
        this.endPos = endPos;
    }
    public Cell getStartPos() {
        return startPos;
    }
    public Cell getEndPos() {
        return endPos;
    }
    public void setStartPos(Cell startPos) {
        this.startPos = startPos;
    }
    public void setEndPos(Cell endPos) {
        this.endPos = endPos;
    }
}
