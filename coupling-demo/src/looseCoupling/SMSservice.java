package looseCoupling;

public class SMSservice implements NotificationService{
    @Override
    public void send(String message){
        System.out.println("SMS : " + message);
    }
}
