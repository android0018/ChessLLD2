package Entities;

public class Board {
    int size;
    Cell[][] board;
    public Board(int size){
        this.size = size;
        board = new Cell[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                board[row][col]=new Cell(row, col, null);
            }
        }
    }
    public Cell getCell(int row, int col){
        return board[row][col];
    }
    public void setCell(int row, int col, Cell cell){
        board[row][col] = cell;
    }
}
