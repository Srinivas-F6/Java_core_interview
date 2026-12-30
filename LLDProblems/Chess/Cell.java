
public class Cell {

    private int row;
    private int col;

    private Piece piece;


    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int row(){
        return row;
    }

    public int col(){
        return col;
    }

    public void setPiece(Piece piece){
        this.piece = piece;
    }

    public Piece getPiece(){
        return piece;
    }

    public boolean isEmpty(){
        return piece == null;
    }
}
