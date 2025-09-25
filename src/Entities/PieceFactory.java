package Entities;

import MoveStrategy.*;

public class PieceFactory {
        public static Piece createPiece(Color color, String pieceType) {
            Piece piece;
            switch (pieceType) {
                case "Knight":
                    piece = new Piece("Knight", new KnightStrategy(), color == Color.Black);
                    break;

                case "Pawn":
                    piece = new Piece("Pawn", new PawnStrategy(), color == Color.Black);
                    break;

                case "Rook":
                    piece = new Piece("Rook", new RookStrategy(), color == Color.Black);
                    break;

                case "Bishop":
                    piece = new Piece("Bishop", new BishopStrategy(), color == Color.Black);
                    break;

                case "Queen":
                    piece = new Piece("Queen", new QueenStrategy(), color == Color.Black);
                    break;

                case "King":
                    piece = new Piece("King", new KingStrategy(), color == Color.Black);
                    break;

                default:
                    throw new IllegalArgumentException("Invalid piece type: " + pieceType);
            }

            return piece;
        }
}
