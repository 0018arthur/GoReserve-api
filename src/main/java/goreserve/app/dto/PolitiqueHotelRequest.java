package goreserve.app.dto;

import java.util.UUID;
import goreserve.app.enums.PrioritePolitiqueEtablissement;
import goreserve.app.enums.StatutPolitiqueEtablissement;

public class PolitiqueHotelRequest {

    private String titre;
    private String categorie;
    private String description;
    private String contenu;
    private PrioritePolitiqueEtablissement priorite = PrioritePolitiqueEtablissement.MOYENNE;
    private String applicableA;
    private String dateEffet;
    private String dateExpiration;
    private StatutPolitiqueEtablissement statut = StatutPolitiqueEtablissement.INACTIF;

    private UUID etablissementTrackingId;

    // --- Getters & Setters ---

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    public PrioritePolitiqueEtablissement getPriorite() {
        return priorite;
    }

    public void setPriorite(PrioritePolitiqueEtablissement priorite) {
        this.priorite = priorite;
    }

    public String getApplicableA() {
        return applicableA;
    }

    public void setApplicableA(String applicableA) {
        this.applicableA = applicableA;
    }

    public String getDateEffet() {
        return dateEffet;
    }

    public void setDateEffet(String dateEffet) {
        this.dateEffet = dateEffet;
    }

    public String getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(String dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public StatutPolitiqueEtablissement getStatut() {
        return statut;
    }

    public void setStatut(StatutPolitiqueEtablissement statut) {
        this.statut = statut;
    }

    public UUID getEtablissementTrackingId() {
        return etablissementTrackingId;
    }

    public void setEtablissementTrackingId(UUID etablissementTrackingId) {
        this.etablissementTrackingId = etablissementTrackingId;
    }
}
