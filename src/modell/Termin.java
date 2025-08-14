package modell;
import java.time.LocalDateTime;

public class Termin {
    private String titel;
    private LocalDateTime datum;

    public Termin(String titel, LocalDateTime datum) {
        this.titel = titel;
        this.datum = datum;
    }

    public String getTitel() { return titel; }
    public LocalDateTime getDatum() { return datum; }
}
