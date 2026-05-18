import tightCoupling.UserService;
import looseCoupling.*;

public class App {
    public static void main(String[] args) throws Exception {
        // UserService userservice = new UserService();
        // userservice.sendNotification("order placed");

        // Loose Coupling
        NotificationService emailService = new EmailService();
        NotificationService smsService = new SMSservice();
        UserServiceLoose userService = new UserServiceLoose(emailService); // yahan emailservice ki jagah smsservice likh denge to vo implement ho jega we just need to change this and not the whole userservice code
        userService.sendNotification("hey there your order has been placed via email");
    }
}
