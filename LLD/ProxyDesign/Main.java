
import java.util.*;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Videos v1 = new MoviesProxy("Sahoo.mp4");
        Videos v2 = new MoviesProxy("Bahubali.mp4");
        Videos v3 = new MoviesProxy("Salaar.mp4");

        v1.play();
        v2.play();
        v3.play();

        v1.play();
        v3.play();
    }
}
