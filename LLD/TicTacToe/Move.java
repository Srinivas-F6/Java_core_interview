public class Move {
    private int row;
    private int col;
    private Players player;


    public Move(int row, int col, Players player){
        this.row = row;
        this.col = col;
        this.player = player;
    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }

    public Players getPlayer(){
        return player;
    }
}
