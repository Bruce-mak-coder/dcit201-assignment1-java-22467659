// Name: Julius Asamoah Darko | Student ID: 22467659 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lab starts at 2pm."));
        service.add(new EmailNotification("student@st.ug.edu.gh",
                "Your DCIT 201 assignment has been posted on Sakai."));
        service.add(new PushNotification("tok_abc12345", "New notice from the faculty"));
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new SmsNotification("0209876543", "A".repeat(200)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
