

public class Main {
    public static void main(String[] args) {
        Notification sms = new Sms(new PSAEncryption(), new ZIPCompression());
        sms.send();
        sms.encrypt();
        sms.compress();

        Notification email = new Email(new RSAEncryption(), new ZIPCompression());
        email.encrypt();
        email.compress();
    }
}
