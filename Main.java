import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ProspectManager manager = new ProspectManager();
        Prospect p1 = new Prospect("Ali Hassan", "TechNova", "ali@technova.com");
        Prospect p2 = new Prospect("Maya Adel", "BrightLabs", "maya@brightlabs.com");
        Prospect p3 = new Prospect("Omar Samir", "ScaleUp Co", "omar@scaleup.com");
        Prospect p4 = new Prospect("Nour Tarek", "VisionX", "nour@visionx.com");
        Prospect p5 = new Prospect("Karim Mostafa", "NextGen", "karim@nextgen.com");

        //dd pros to manager
        manager.addProspect(p1);
        manager.addProspect(p2);
        manager.addProspect(p3);
        manager.addProspect(p4);
        manager.addProspect(p5);

        // statuses
        p1.updateStatus(Status.REPLIED);
        p2.updateStatus(Status.MEETING_BOOKED);
        p3.updateStatus(Status.CLOSED);
        p4.updateStatus(Status.EMAIL_SENT);
        p5.updateStatus(Status.NOT_INTERESTED);

        // mnually set some last contact dates to 4 days ago
        p4.setLastContactDate(LocalDate.now().minusDays(4));
        p1.setLastContactDate(LocalDate.now().minusDays(4));

        // print who needs follow-up
        System.out.println("=== Prospects Needing Follow-Up ===");

        List<Prospect> followUps = manager.getNeedingFollowUp();

        for (Prospect prospect : followUps) {
            System.out.println(prospect.getName() +
                    " | Company: " + prospect.getCompanyName() +
                    " | Status: " + prospect.getStatus());
        }

        //print reply rate
        double replyRate = manager.calculateReplyRate();
        System.out.println("\nReply Rate: " + (replyRate * 100) + "%");

        double closeRate = manager.calculateCloseRate();
        System.out.println("Close Rate: " + (closeRate * 100) + "%");
    }
}