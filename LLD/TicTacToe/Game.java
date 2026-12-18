public class Game{

    private Board board;
    private Players[] players;
    private int currentIdx = 0;

    private GameStatus gameStatus = GameStatus.In_Progress;

    public Game(Players p1, Players p2){
        if(p1.getSymbol() == p2.getSymbol()){
            throw new IllegalArgumentException("Symbols should be different");
        }
        this.board = new Board();
        this.players = new Players[]{p1,p2};
    }

    public void mark(Move move){
        if(gameStatus != GameStatus.In_Progress){
            throw new IllegalArgumentException("Game Already Completed");
        }

        Players currentPlayer = players[currentIdx];

        if(currentPlayer != move.getPlayer()){
            throw new IllegalArgumentException("Not your turn");
        }

        board.markOnGrid(move.getRow(), move.getCol(), move.getPlayer());

        if(board.hasWinningLine(move.getPlayer().getSymbol())){
           gameStatus = currentPlayer.getSymbol() == Symbol.X ? gameStatus.X_Won : gameStatus.O_Won;
           throw new IllegalArgumentException(""+currentPlayer.getName()+" won this game");
        }

        currentIdx = (currentIdx + 1)%2;
    }

    public void display(){
        board.displayBoard();
    }
}