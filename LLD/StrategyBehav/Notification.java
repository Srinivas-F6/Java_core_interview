


public abstract class Notification {

    private EncryptionStrategy encryptionStrategy;
    private CompressionStrategy compressionStrategy;

    public Notification(EncryptionStrategy encryptionStrategy, CompressionStrategy compressionStrategy){
        this.encryptionStrategy = encryptionStrategy;
        this.compressionStrategy = compressionStrategy;
    }

    abstract void send();

    public void encrypt(){
        encryptionStrategy.encrypt();
    }

    public void compress(){
        compressionStrategy.compress();
    }
}
