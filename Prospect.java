import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Prospect {

    private String name;
    private String companyName;
    private String email;
    private Status status;
    private LocalDate lastContactDate;
    private int followUpCount;
    private List<String> notes;

    public Prospect(String name, String companyName, String email) {
        this.name = name;
        this.companyName = companyName;
        this.email = email;
        this.status = Status.LEAD_ADDED;
        this.lastContactDate = LocalDate.now();
        this.followUpCount = 0;
        this.notes = new ArrayList<>();
    }

    public String getName() {
        return this.name;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public String getEmail() {
        return this.email;
    }

    public Status getStatus() {
        return this.status;
    }

    public LocalDate getLastContactDate() {
        return this.lastContactDate;
    }

    public int getFollowUpCount() {
        return this.followUpCount;
    }

    public List<String> getNotes() {
        return this.notes;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setLastContactDate(LocalDate lastContactDate) {
        this.lastContactDate = lastContactDate;
    }

    public void setFollowUpCount(int followUpCount) {
        this.followUpCount = followUpCount;
    }

    public void updateStatus(Status newStatus) {
        this.status = newStatus;
        this.lastContactDate = LocalDate.now();
    }

    public void incrementFollowUp() {
        this.followUpCount++;
        this.lastContactDate = LocalDate.now();
    }

    public void addNote(String note) {
        this.notes.add(note);
    }
}