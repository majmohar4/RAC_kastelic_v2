import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Poll {
    private Long id;
    private String vprasanje;
    private LocalDateTime openedAt;
    private LocalDateTime closedAt;

    public Poll(Long id, String vprasanje, LocalDateTime openedAt, LocalDateTime closedAt) {
        this.id = id;
        this.vprasanje = vprasanje;
        this.openedAt = openedAt;
        this.closedAt = closedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVprasanje() {
        return vprasanje;
    }

    public void setVprasanje(String vprasanje) {
        this.vprasanje = vprasanje;
    }

    public LocalDateTime getOpenedAt() {
        return openedAt;
    }

    public void setOpenedAt(LocalDateTime openedAt) {
        this.openedAt = openedAt;
    }

    public LocalDateTime getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(LocalDateTime closedAt) {
        this.closedAt = closedAt;
    }

    // Helperji za bralno obliko datuma (3. naloga)
    public String getOpenedAtFormatted() {
        if (openedAt == null) return "";
        return openedAt.format(DateTimeFormatter.ofPattern("dd. MM. yyyy HH:mm"));
    }

    public String getClosedAtFormatted() {
        if (closedAt == null) return "";
        return closedAt.format(DateTimeFormatter.ofPattern("dd. MM. yyyy HH:mm"));
    }
    @Override
    public String toString() {
        return id + " - " + vprasanje;
}
}
