package goreserve.app.dto;

import java.time.LocalDate;
import java.util.UUID;

public class FactureReservationTableResponse {

    private UUID trackingId;
    private LocalDate dateEmission;
    private double montantTotal;
    private boolean estPaye;
    private String modePaiement;

    private UUID reservationTrackingId;
    private String nomClient;
    private String emailClient;
    private String telephoneClient;
    private LocalDate dateReservation;
    private String heureReservation;

    public UUID getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }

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

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getEmailClient() {
        return emailClient;
    }

    public void setEmailClient(String emailClient) {
        this.emailClient = emailClient;
    }

    public String getTelephoneClient() {
        return telephoneClient;
    }

    public void setTelephoneClient(String telephoneClient) {
        this.telephoneClient = telephoneClient;
    }

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(LocalDate dateReservation) {
        this.dateReservation = dateReservation;
    }

	public String getHeureReservation() {
		return heureReservation;
	}

	public void setHeureReservation(String heureReservation) {
		this.heureReservation = heureReservation;
	}
   
}
