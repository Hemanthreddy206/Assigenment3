// Step 1: Notification Interface
interface Notification {
    void notifyUser();
}

// Step 2: Concrete Implementations
class EmailNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an Email Notification...");
    }
}

class SMSNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an SMS Notification...");
    }
}

class PushNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending a Push Notification...");
    }
}

// Step 3: Factory Class
class NotificationFactory {
    public Notification createNotification(String type) {
        if (type == null || type.isEmpty()) {
            return null;
        }
        switch (type.toLowerCase()) {
            case "email":
                return new EmailNotification();
            case "sms":
                return new SMSNotification();
            case "push":
                return new PushNotification();
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}

// Step 4: Client Code (Main Class)
public class FactoryPatternDemo {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();

        // Get Email Notification
        Notification email = factory.createNotification("email");
        email.notifyUser();

        // Get SMS Notification
        Notification sms = factory.createNotification("sms");
        sms.notifyUser();

        // Get Push Notification
        Notification push = factory.createNotification("push");
        push.notifyUser();
    }
}
