package goreserve.app.dto;

import java.util.UUID;

public class HeuresTravailResponse {

    private UUID trackingId;

    private String jourSemaine;
    private String heureOuverture;
    private String heureFermeture;
    private boolean estFerme;

    private UUID etablissementTrackingId;
    private String nomEtablissement;
    private String localisationEtablissement;

    // --- Getters & Setters ---
    public UUID getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }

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

    public String getNomEtablissement() {
        return nomEtablissement;
    }

    public void setNomEtablissement(String nomEtablissement) {
        this.nomEtablissement = nomEtablissement;
    }

    public String getLocalisationEtablissement() {
        return localisationEtablissement;
    }

    public void setLocalisationEtablissement(String localisationEtablissement) {
        this.localisationEtablissement = localisationEtablissement;
    }
}
