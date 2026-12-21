class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}


class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}


class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

// Child class 3
class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Overriding4 {

    
    static void send(Notification n, String message) {
        n.sendNotification(message);
    }

    public static void main(String[] args) {

        
        Notification n;

        n = new EmailNotification();
        send(n, "Welcome to our organization!");

        n = new SMSNotification();
        send(n, "Your OTP is 123456");

        n = new PushNotification();
        send(n, "You have a new notification");
    }
}