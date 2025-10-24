package goreserve.app.dto;

import java.time.LocalDate;
import java.util.UUID;

public class FactureReservationTableRequest {

    private LocalDate dateEmission;
    private double montantTotal;
    private boolean estPaye;
    private String modePaiement;

    private UUID reservationTrackingId; // Pour lier la facture à une réservation existante

    public LocalDate getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(LocalDate dateEmission) {
        this.dateEmission = dateEmission;
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public boolean isEstPaye() {
        return estPaye;
    }

    public void setEstPaye(boolean estPaye) {
        this.estPaye = estPaye;
    }

    public String getModePaiement() {
        return modePaiement;
    }

    public void setModePaiement(String modePaiement) {
        this.modePaiement = modePaiement;
    }

    public UUID getReservationTrackingId() {
        return reservationTrackingId;
    }

    public void setReservationTrackingId(UUID reservationTrackingId) {
        this.reservationTrackingId = reservationTrackingId;
    }
}
