package tp7;
public class Equipement {
    private String id;
    private String marque;
    private String modele;
    private double tarifJournalier;
    private boolean disponible;

    public Equipement(String id, String marque, String modele, double tarifJournalier) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
        this.disponible = true;
    }

    public String getId() { return id; }
    public double getTarifJournalier() { return tarifJournalier; }
    public void setTarifJournalier(double tarifJournalier) { this.tarifJournalier = tarifJournalier; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "[" + id + "] " + marque + " " + modele + " - " + tarifJournalier + " DT/j"
               + (disponible ? " (Disponible)" : " (Loué)");
    }
}

