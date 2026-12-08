package tp7;
import java.util.ArrayList;

public class AgenceLocation {
    private ArrayList<Equipement> parc;

    public AgenceLocation() {
        this.parc = new ArrayList<>();
    }

    public void enregistrerEquipement(Equipement e) {
        if (rechercherParId(e.getId()) != null) {
            System.out.println("Erreur : Un équipement avec l'ID " + e.getId() + " existe déjà.");
            return;
        }
        parc.add(e);
        System.out.println("Équipement ajouté : " + e.getId());
    }

  
    public void afficherDisponibles() {
        System.out.println("--- Équipements disponibles ---");
        boolean trouve = false;
        for (Equipement e : parc) {
            if (e.isDisponible()) {
                System.out.println(e);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun équipement disponible actuellement.");
        }
    }


    public Equipement rechercherParId(String id) {
        for (Equipement e : parc) {
            if (e.getId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<Equipement> rechercherParTarifMax(double tarifMax) {
        ArrayList<Equipement> resultat = new ArrayList<>();
        for (Equipement e : parc) {
            if (e.isDisponible() && e.getTarifJournalier() <= tarifMax) {
                resultat.add(e);
            }
        }
        return resultat;
    }

    public boolean modifierTarif(String id, double nouveauTarif) {
        Equipement e = rechercherParId(id);
        if (e != null && nouveauTarif > 0) {
            e.setTarifJournalier(nouveauTarif);
            System.out.println("Tarif mis à jour pour " + id + " : " + nouveauTarif + " DT/jour.");
            return true;
        }
        System.out.println("Modification impossible (ID introuvable ou tarif invalide).");
        return false;
    }

    public boolean supprimerEquipement(String id) {
        Equipement e = rechercherParId(id);
        if (e == null) {
            System.out.println("Équipement introuvable : " + id);
            return false;
        }
        if (!e.isDisponible()) {
            System.out.println("Suppression refusée : l'équipement " + id + " est actuellement en location.");
            return false;
        }
        parc.remove(e);
        System.out.println("Équipement supprimé du parc : " + id);
        return true;
    }


    public boolean louerEquipement(String id) {
        Equipement e = rechercherParId(id);
        if (e == null) {
            System.out.println("Équipement introuvable : " + id);
            return false;
        }
        if (!e.isDisponible()) {
            System.out.println("L'équipement " + id + " est déjà loué.");
            return false;
        }
        e.setDisponible(false);
        System.out.println("Location enregistrée pour : " + id);
        return true;
    }

    public boolean retournerEquipement(String id) {
        Equipement e = rechercherParId(id);
        if (e == null) {
            System.out.println("Équipement introuvable : " + id);
            return false;
        }
        if (e.isDisponible()) {
            System.out.println("L'équipement " + id + " était déjà disponible au parc.");
            return false;
        }
        e.setDisponible(true);
        System.out.println("Retour enregistré pour : " + id + " (de nouveau disponible).");
        return true;
    }
}