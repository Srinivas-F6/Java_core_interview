import java.util.*;
public class Movies implements Videos{

    public String fileName;

    public Movies(String fileName) throws InterruptedException{
       this.fileName = fileName;
       this.loadMovie();
    }

    public void loadMovie() throws InterruptedException{
        System.out.println("Movie is loading from server ....");
        Thread.sleep(5000);
    }

    @Override 
    public void play(){
        System.out.println("Video is Playing "+fileName);
    }
    
}
