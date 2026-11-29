import java.util.*;

public class WonderLandChannel {

    List<YoutubeSubscribers> subscriberList = new ArrayList<>();

    private String fileName;
    private String fileFormat;
    private int videoId;

    public String getFileName(){
        return fileName;
    }

    public int getVideoId(){
        return videoId;
    }

    public void subscribe(YoutubeSubscribers subscriber){
        subscriberList.add(subscriber);
        System.out.println("Subscribed by "+ subscriber.getName());
    }


    public void notifySubscribers(){
        for(YoutubeSubscribers subscriber: subscriberList){
            subscriber.update(this);
        }
    }

    public void uploadVideo(String fileName, String fileFormat, int videoId){
        this.fileName = fileName;
        this.fileFormat = fileFormat;
        this.videoId = videoId;
        System.out.println("Video has uploaded");
        notifySubscribers();
    }
    
}
