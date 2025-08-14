package modell;
import java.util.ArrayList;
import java.util.List;
public class TerminKalender {
    private List<Termin> termine = new ArrayList<>();

    public void addTermin(Termin termin) {
        termine.add(termin);
    }

    public void removeTermin(Termin termin) {
        termine.remove(termin);
    }

    public List<Termin> getTermine() {
        return termine;
    }
}
