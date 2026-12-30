public class Main{
    public static void main(String[] args){
        Game game = new Game();
        System.out.println(game.getPlayer1().getName());
        System.out.println(game.getPlayer2().getName());

        System.out.println(game.getBoard().getCell(2, 3).isEmpty());

        game.displayBoard(); 
    } 
}