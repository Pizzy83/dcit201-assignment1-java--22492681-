public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543",
                "Reminder: course registration closes soon. ".repeat(5)));
        service.add(new EmailNotification("ama@uni.edu.gh",
                "Your exam timetable has been published on the student portal."));
        service.add(new PushNotification("tok_abc12345", "New grade posted."));
        service.add(new SmsNotification("12345", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
    // Notification n = new Notification("0241234567", "Hi");
}
