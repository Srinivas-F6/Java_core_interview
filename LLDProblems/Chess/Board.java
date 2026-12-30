
public class Board {

    private Cell[][] board;
    private Cell cell;

    public Board() {
        board = new Cell[8][8];
        initializeBoard();
        initializePieces();
    }

    public void initializeBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = new Cell(i, j);
            }
        }
    }

    public void initializePieces() {
        for (int i = 0; i < 8; i++) {
            board[1][i].setPiece(new Pawn(Color.Black));
        }

        for (int i = 0; i < 8; i++) {
            board[6][i].setPiece(new Pawn(Color.White));
        }

        board[0][2].setPiece(new Bishops(Color.Black));
        board[0][5].setPiece(new Bishops(Color.Black));

        board[0][1].setPiece(new Knights(Color.Black));
        board[0][6].setPiece(new Knights(Color.Black));

        board[0][0].setPiece(new Rooks(Color.Black));
        board[0][7].setPiece(new Rooks(Color.Black));

        board[0][3].setPiece(new Queen(Color.Black));
        board[0][4].setPiece(new King(Color.Black));

        // White
        board[7][2].setPiece(new Bishops(Color.White));
        board[7][5].setPiece(new Bishops(Color.White));

        board[7][1].setPiece(new Knights(Color.White));
        board[7][6].setPiece(new Knights(Color.White));

        board[7][0].setPiece(new Rooks(Color.White));
        board[7][7].setPiece(new Rooks(Color.White));

        board[7][3].setPiece(new Queen(Color.White));
        board[7][4].setPiece(new King(Color.White));
    }

    public Cell getCell(int row, int col) {
        return board[row][col];
    }

    public void displayBoard(){
        for(int i=0; i<8; i++){
            for(int j=0; j<8; j++){
                if(board[i][j].isEmpty()){
                    System.out.print(null +" ");
                }
                else{
                   System.out.print(board[i][j].getPiece().getName()+" ");
                }
            }
            System.out.println();
        }
    }

}
