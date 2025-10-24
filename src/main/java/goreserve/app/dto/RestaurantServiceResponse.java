package goreserve.app.dto;

import java.util.UUID;

import goreserve.app.enums.DisponibiliteService;
import goreserve.app.enums.StatutService;
import goreserve.app.enums.TypePrixService;

public class RestaurantServiceResponse {

    private UUID trackingId;

    private String nom;
    private String description;
    private TypePrixService typePrix;
    private DisponibiliteService disponibilite;
    private StatutService statut;
    private boolean reservationRequise;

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

    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public TypePrixService getTypePrix() {
        return typePrix;
    }
    public void setTypePrix(TypePrixService typePrix) {
        this.typePrix = typePrix;
    }

    public DisponibiliteService getDisponibilite() {
        return disponibilite;
    }
    public void setDisponibilite(DisponibiliteService disponibilite) {
        this.disponibilite = disponibilite;
    }

    public StatutService getStatut() {
        return statut;
    }
    public void setStatut(StatutService statut) {
        this.statut = statut;
    }

    public boolean isReservationRequise() {
        return reservationRequise;
    }
    public void setReservationRequise(boolean reservationRequise) {
        this.reservationRequise = reservationRequise;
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
