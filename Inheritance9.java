
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void display() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    void display() {
        System.out.println("\n--- EMAIL NOTIFICATION ---");
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;

        if (this.message.length() > characterLimit) {
            this.message = this.message.substring(0, characterLimit);
        }
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    void display() {
        System.out.println("\n--- SMS NOTIFICATION ---");
        super.display();
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Character Limit: " + characterLimit);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        this.deviceId = p.deviceId;
        this.priority = p.priority;
    }

    void display() {
        System.out.println("\n--- PUSH NOTIFICATION ---");
        super.display();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class Inheritance9 {
    public static void main(String[] args) {

        String recipient = "Arun";
        String message = "Welcome to Java Programming";

        EmailNotification email =
            new EmailNotification(recipient, message,
                                  "Java Course", true);

        SMSNotification sms =
            new SMSNotification(recipient, message,
                                "9876543210", 10);

        PushNotification push =
            new PushNotification(recipient, message,
                                 "DEVICE123", "High");

        
        EmailNotification emailCopy =
            new EmailNotification(email);

        SMSNotification smsCopy =
            new SMSNotification(sms);

        PushNotification pushCopy =
            new PushNotification(push);

        
        emailCopy.display();
        smsCopy.display();
        pushCopy.display();
    }
}
