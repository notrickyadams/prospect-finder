import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProspectManager {

    private List<Prospect> prospects;

    public ProspectManager() {
        this.prospects = new ArrayList<>();
    }

    public void addProspect(Prospect prospect) {
        this.prospects.add(prospect);
    }

    // smart follow-up filter
    public List<Prospect> getNeedingFollowUp() {

        List<Prospect> result = new ArrayList<>();
        LocalDate threeDaysAgo = LocalDate.now().minusDays(3);

        for (Prospect prospect : prospects) {

            boolean isOldEnough =
                    !prospect.getLastContactDate().isAfter(threeDaysAgo);

            boolean isStillActive =
                    prospect.getStatus() != Status.CLOSED &&
                            prospect.getStatus() != Status.NOT_INTERESTED &&
                            prospect.getStatus() != Status.REPLIED &&
                            prospect.getStatus() != Status.MEETING_BOOKED;

            if (isOldEnough && isStillActive) {
                result.add(prospect);
            }
        }

        return result;
    }

    // get all prospects by a specific status
    public List<Prospect> getByStatus(Status status) {

        List<Prospect> result = new ArrayList<>();

        for (Prospect prospect : prospects) {
            if (prospect.getStatus() == status) {
                result.add(prospect);
            }
        }

        return result;
    }

    //calculate reply rate
    public double calculateReplyRate() {

        if (prospects.isEmpty()) {
            return 0.0;
        }

        int repliedCount = 0;

        for (Prospect prospect : prospects) {
            if (prospect.getStatus() == Status.REPLIED ||
                    prospect.getStatus() == Status.MEETING_BOOKED ||
                    prospect.getStatus() == Status.CLOSED) {

                repliedCount++;
            }
        }

        return (double) repliedCount / prospects.size();
    }

    // calculate close rate
    public double calculateCloseRate() {

        if (prospects.isEmpty()) {
            return 0.0;
        }

        int closedCount = 0;

        for (Prospect prospect : prospects) {
            if (prospect.getStatus() == Status.CLOSED) {
                closedCount++;
            }
        }

        return (double) closedCount / prospects.size();
    }
}