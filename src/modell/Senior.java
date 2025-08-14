package modell;

public class Senior extends Benutzer {
    private Pflegekraft pflegekraft;
    private Gesundheit gesundheitsdaten;

    public Senior() {}

    public Pflegekraft getPflegekraft() { return pflegekraft; }
    public void setPflegekraft(Pflegekraft pflegekraft) { this.pflegekraft = pflegekraft; }

    public Gesundheit getGesundheitsdaten() { return gesundheitsdaten; }
    public void setGesundheitsdaten(Gesundheit gesundheitsdaten) { this.gesundheitsdaten = gesundheitsdaten; }

    @Override
    public String toString() {
        return "Senior: " + name;
    }


}
