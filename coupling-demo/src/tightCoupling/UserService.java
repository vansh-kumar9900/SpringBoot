package tightCoupling;
public class UserService {
    notificationService notificationservice = new notificationService();

    public void sendNotification(String message){

        notificationservice.send("hello , " + message);
    }
}
