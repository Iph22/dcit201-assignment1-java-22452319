// Name: David Iphy
// Student ID: 22452319
// Question 4

public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // this message is longer than 160 characters, so it costs 2 x 0.05
        String longMessage = "Dear student, the DCIT 201 lecture on Monday has been moved to the main "
                + "auditorium. Please come 15 minutes early, bring your student ID card and "
                + "sit according to your lab group. Thank you.";

        service.add(new SmsNotification("0241234567", "Lab starts at 9am"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This number is not valid"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment has been marked. Check Sakai."));
        service.add(new EmailNotification("ama.ug.edu.gh", "This email has no @ sign"));
        service.add(new PushNotification("tok_abc12345", "New notice posted"));
        service.add(new PushNotification("tok_1", "This token is too short"));

        System.out.println("Long message length: " + longMessage.length());

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2027-01-15 08:00");
    }
}
