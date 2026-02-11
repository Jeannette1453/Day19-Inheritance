public class Main {
    public static void main(String[] args) {

        NotificationService service1 = new EmailNotification();
        service1.sendNotification("Welcome to the system");

        NotificationService service2 = new SMSNotification();
        service2.sendNotification("Meeting reminder");
        NotificationService service3 = new PushNotification("DEV-001");
        service3.sendNotification("New message received");


        service3.setDefaultPriority("HIGH");
    }
}
