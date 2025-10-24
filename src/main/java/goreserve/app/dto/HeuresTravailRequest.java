package goreserve.app.dto;

import java.util.UUID;

public class HeuresTravailRequest {

    private String jourSemaine;      
    private String heureOuverture;   
    private String heureFermeture;   
    private boolean estFerme = false;

    private UUID etablissementTrackingId; 

    // --- Getters & Setters ---

    public String getJourSemaine() {
        return jourSemaine;
    }

    public void setJourSemaine(String jourSemaine) {
        this.jourSemaine = jourSemaine;
    }

    public String getHeureOuverture() {
        return heureOuverture;
    }

    public void setHeureOuverture(String heureOuverture) {
        this.heureOuverture = heureOuverture;
    }

    public String getHeureFermeture() {
        return heureFermeture;
    }

    public void setHeureFermeture(String heureFermeture) {
        this.heureFermeture = heureFermeture;
    }

    public boolean isEstFerme() {
        return estFerme;
    }

    public void setEstFerme(boolean estFerme) {
        this.estFerme = estFerme;
    }

    public UUID getEtablissementTrackingId() {
        return etablissementTrackingId;
    }

    public void setEtablissementTrackingId(UUID etablissementTrackingId) {
        this.etablissementTrackingId = etablissementTrackingId;
    }
}
