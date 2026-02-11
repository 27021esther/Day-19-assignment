package InterfaceTask;

public class PushNotification implements NotificationService {

    private String deviceId;

    public PushNotification(String deviceId) {
        this.deviceId = deviceId;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending push notification to device: " + deviceId);
        System.out.println("Message: " + message);
    }

    @Override
    public void priority(String level) {
        System.out.println("Priority level set to: " + level);
    }
}
