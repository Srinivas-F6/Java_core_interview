

public class Game {
    private Board board;
    private Player player1;
    private Player player2;

    public Game(){
        this.board = new Board();
        this.player1 = new Player("Srinivas",Color.Black);
        this.player2 = new Player("Ayush", Color.White);
    }

    public Board getBoard(){
        return board;
    }

    public void displayBoard(){
        board.displayBoard();
    }

    public Player getPlayer1(){
        return player1;
    }

    public Player getPlayer2(){
        return player2;
    }
    
}
