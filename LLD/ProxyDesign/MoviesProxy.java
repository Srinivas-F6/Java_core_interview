
import java.util.*;
public class MoviesProxy implements Videos{
    
    public String fileName;
    public Videos videos;

    public MoviesProxy(String fileName){
        this.fileName = fileName;
    }

    @Override
    public void play() throws InterruptedException{
        if(videos == null){
            videos = new Movies(fileName);
        }
        videos.play();
    }


}
