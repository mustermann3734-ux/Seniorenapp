package modell;


    public abstract class Benutzer {
        protected int benutzerId;
        protected String email;
        protected String name;
        protected int mobilnummer;
        protected String strasse;
        protected String stadt;
        protected String adresse;
        protected String passwort;

        public int getBenutzerId() { return benutzerId; }
        public void setBenutzerId(int id) { this.benutzerId = id; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public abstract String toString();
    }

