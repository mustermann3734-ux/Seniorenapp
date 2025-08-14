package modell;


    public class Gesundheit {
        private double gewicht;
        private double blutdruck;
        private double puls;

        public Gesundheit(double gewicht, double blutdruck, double puls) {
            this.gewicht = gewicht;
            this.blutdruck = blutdruck;
            this.puls = puls;
        }

        public void aktualisieren(double gewicht, double blutdruck, double puls) {
            this.gewicht = gewicht;
            this.blutdruck = blutdruck;
            this.puls = puls;
        }
    }
