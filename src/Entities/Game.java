package Entities;

import java.util.*;

public class Game {
    public static Game instance=null;
    Deque<Player> players=new ArrayDeque<>();
    Board board=new Board(8);
    GameState gamestate= GameState.RUNNING;
    //maxmoves counter to be kept for draw condition
    private Game(Deque<Player> players){
        this.players=players;
    }
    public static Game getInstance(Deque<Player> players){
        if(instance==null){
            synchronized (Game.class){
                if(instance==null){
                    instance=new Game(players);
                }
            }
        }
        return instance;
    }
    public boolean checkWinner(Piece piece){
        if(piece.pieceType.equalsIgnoreCase("King")){
            return true;
        }
        return false;
    }
    public void setBoard(){
        for(int i=0;i<8;i++){
            Cell cell=new Cell(1,i,PieceFactory.createPiece(Color.White,"Pawn"));
            board.setCell(1,i,cell);
        }
        for(int i=0;i<8;i++){
            Cell cell=new Cell(6,i,PieceFactory.createPiece(Color.Black,"Pawn"));
            board.setCell(6,i,cell);
        }
        board.setCell(0, 0, new Cell(0, 0, PieceFactory.createPiece(Color.White, "Rook")));
        board.setCell(0, 7, new Cell(0, 7, PieceFactory.createPiece(Color.White, "Rook")));
        board.setCell(0, 1, new Cell(0, 1, PieceFactory.createPiece(Color.White, "Knight")));
        board.setCell(0, 6, new Cell(0, 6, PieceFactory.createPiece(Color.White, "Knight")));
        board.setCell(0, 2, new Cell(0, 2, PieceFactory.createPiece(Color.White, "Bishop")));
        board.setCell(0, 5, new Cell(0, 5, PieceFactory.createPiece(Color.White, "Bishop")));
        board.setCell(0, 3, new Cell(0, 3, PieceFactory.createPiece(Color.White, "Queen")));
        board.setCell(0, 4, new Cell(0, 4, PieceFactory.createPiece(Color.White, "King")));

        board.setCell(7, 0, new Cell(7, 0, PieceFactory.createPiece(Color.Black, "Rook")));
        board.setCell(7, 7, new Cell(7, 7, PieceFactory.createPiece(Color.Black, "Rook")));
        board.setCell(7, 1, new Cell(7, 1, PieceFactory.createPiece(Color.Black, "Knight")));
        board.setCell(7, 6, new Cell(7, 6, PieceFactory.createPiece(Color.Black, "Knight")));
        board.setCell(7, 2, new Cell(7, 2, PieceFactory.createPiece(Color.Black, "Bishop")));
        board.setCell(7, 5, new Cell(7, 5, PieceFactory.createPiece(Color.Black, "Bishop")));
        board.setCell(7, 3, new Cell(7, 3, PieceFactory.createPiece(Color.Black, "Queen")));
        board.setCell(7, 4, new Cell(7, 4, PieceFactory.createPiece(Color.Black, "King")));
        return;
    }
    public void startGame(){
        Scanner scanner = new Scanner(System.in);
        while(gamestate==GameState.RUNNING){
            Player player=players.peekFirst();
            int startRow=scanner.nextInt();
            int startCol=scanner.nextInt();
            int endRow=scanner.nextInt();
            int endCol=scanner.nextInt();
            Piece piecesource = board.getCell(startRow,startCol).getPiece();
            if(piecesource==null){
                System.out.println("Invalid piece selection. Choose again!");
                continue;
            }
            Piece piecetarget=board.getCell(endRow,endCol).getPiece();
            boolean color = (player.getColor()==Color.Black);
            if (piecesource.isBlack != color) {
                System.out.println("Invalid piece selection. Choose again!");
                continue;
            }
            if(piecesource.pieceStrategy.canMove(board.getCell(startRow,startCol),board.getCell(endRow,endCol),board) && piecesource.getPieceStrategy().validMove(board.getCell(startRow,startCol),board.getCell(endRow,endCol),board)){
                    board.getCell(startRow,startCol).setPiece(null);
                    board.getCell(endRow,endCol).setPiece(piecesource);
                    if(piecetarget!=null && checkWinner(piecetarget)){
                        if(player.color==Color.White){
                            gamestate=GameState.WHITEWON;
                        }
                        else{
                            gamestate=GameState.BLACKWON;
                        }
                    }
                    players.removeFirst();
                    players.addLast(player);
            }
            else{
                System.out.println("Choose the co-ordinates again");
            }
        }
        if(gamestate==GameState.WHITEWON){
            System.out.println("White win!");
        }
        else if(gamestate==GameState.BLACKWON){
            System.out.println("Black win!");
        }
        else{
            System.out.println("Draw!");
        }
    }
}
