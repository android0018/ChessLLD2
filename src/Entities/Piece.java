package Entities;

import MoveStrategy.PieceStrategy;

public class Piece {
    String pieceType;
    PieceStrategy pieceStrategy;
    boolean isBlack;

    public Piece(String pieceType, PieceStrategy pieceStrategy, boolean isBlack) {
        this.pieceType = pieceType;
        this.pieceStrategy = pieceStrategy;
        this.isBlack = isBlack;
    }
    public String getPieceType() {
        return pieceType;
    }
    public void setPieceType(String pieceType) {
        this.pieceType = pieceType;
    }
    public PieceStrategy getPieceStrategy() {
        return pieceStrategy;
    }
    public void setPieceStrategy(PieceStrategy pieceStrategy) {
        this.pieceStrategy = pieceStrategy;
    }
    public boolean isBlack() {
        return isBlack;
    }
    public void setIsBlack(boolean isBlack) {
        this.isBlack = isBlack;
    }

}
