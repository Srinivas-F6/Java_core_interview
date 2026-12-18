
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        Players p1 = new Players("Srinivas", Symbol.X);
        Players p2 = new Players("Pranthi", Symbol.O);

        Game game = new Game(p1, p2);

        try {
            for (int i = 0; i < 9; i++) {
                int row = sc.nextInt();
                int col = sc.nextInt();
                int player = sc.nextInt();
                Players p = player == 1 ? p1 : p2;

                game.mark(new Move(row, col, p));
            }

        } finally {
            game.display();
        }
    }
}
