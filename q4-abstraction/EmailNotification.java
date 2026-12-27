// Name: David Iphy
// Student ID: 22452319
// Question 4

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        int atPosition = getRecipient().indexOf("@");
        int dotPosition = getRecipient().lastIndexOf(".");
        // indexOf gives -1 when there is no @
        return atPosition != -1 && dotPosition > atPosition;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
