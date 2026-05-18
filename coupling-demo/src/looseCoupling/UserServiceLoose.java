package looseCoupling;

public class UserServiceLoose {

    NotificationService notificationService;

    public UserServiceLoose(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void sendNotification(String message){
        notificationService.send(message);
    }
}
