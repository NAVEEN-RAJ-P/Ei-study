import java.util.logging.*;

interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("EMAIL sent: " + message);
    }
}

class SMSNotification implements Notification {
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class NotificationFactory {
    public static Notification create(String type) {
        if ("email".equalsIgnoreCase(type)) return new EmailNotification();
        if ("sms".equalsIgnoreCase(type)) return new SMSNotification();
        throw new IllegalArgumentException("Unknown notification type: " + type);
    }
}

public class FactoryExample {
    public static void main(String[] args) {
        Notification n1 = NotificationFactory.create("email");
        n1.send("Hello via Email");

        Notification n2 = NotificationFactory.create("sms");
        n2.send("Hello via SMS");
    }
}
