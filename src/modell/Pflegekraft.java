package modell;

import java.util.ArrayList;
import java.util.List;



    public class Pflegekraft extends Benutzer {
        private List<Senior> senioren = new ArrayList<>();

        public List<Senior> getSenioren() { return senioren; }
        public void setSenioren(List<Senior> senioren) { this.senioren = senioren; }

        @Override
        public String toString() {
            return "Pflegekraft: " + name;
        }
}
