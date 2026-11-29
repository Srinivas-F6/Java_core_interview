

public class Main {
    public static void main(String[] args){
        YoutubeSubscribers subscriber1 = new YoutubeSubscribers("srinivas", 1);
        YoutubeSubscribers subscriber2 = new YoutubeSubscribers("charan", 2);
        YoutubeSubscribers subscriber3 = new YoutubeSubscribers("lakshman", 3);

        WonderLandChannel wonderLand = new WonderLandChannel();
        wonderLand.subscribe(subscriber1);
        wonderLand.subscribe(subscriber3);
        wonderLand.subscribe(subscriber2);

        wonderLand.uploadVideo("Billa", "mp4",2);
    }
}
