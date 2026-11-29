

public class YoutubeSubscribers {
    private String name;
    private int id;

    public YoutubeSubscribers(String name, int id){
        this.name = name;
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void update(WonderLandChannel channel){
        System.out.println("The video is  "+channel.getFileName()+" and number is "+channel.getVideoId()+" "+name);
    }
}
