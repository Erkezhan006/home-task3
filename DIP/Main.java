package DIP;

public class Main {
    public static void main(String[] args) {
        NotificationService emailService =
                new NotificationService(new EmailSender());
        emailService.sendNotification("Your order is confirmed!");

        NotificationService smsService =
                new NotificationService(new SmsSender());
        smsService.sendNotification("Payment successful!");
    }
}
