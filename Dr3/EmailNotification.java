package Dr3;

public class EmailNotification implements INotification {
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
