package goreserve.app.dto;

import java.util.UUID;

public class ServiceReservationChambreResponse {

    private UUID trackingId;              
    private UUID serviceTrackingId;          
    private UUID reservationChambreTrackingId;      
    private String nom;                      
    private double prix;                     
    private int nombreJours;                 
    private double total;                    

    // --- Getters & Setters ---
    public UUID getTrackingId() {
        return trackingId;
    }
    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }

    public UUID getServiceTrackingId() {
        return serviceTrackingId;
    }
    public void setServiceTrackingId(UUID serviceTrackingId) {
        this.serviceTrackingId = serviceTrackingId;
    }

    public UUID getReservationChambreTrackingId() {
        return reservationChambreTrackingId;
    }
    public void setReservationChambreTrackingId(UUID reservationChambreTrackingId) {
        this.reservationChambreTrackingId = reservationChambreTrackingId;
    }

    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }
    public void setPrix(double prix) {
        this.prix = prix;
        recalculerTotal();
    }

    public int getNombreJours() {
        return nombreJours;
    }
    public void setNombreJours(int nombreJours) {
        this.nombreJours = nombreJours;
        recalculerTotal();
    }

    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }

    // --- Méthode utilitaire ---
    private void recalculerTotal() {
        this.total = this.prix * this.nombreJours;
    }
}
