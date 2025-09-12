package goreserve.app.dto;


import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import goreserve.app.enums.StatutReservationChambre;



public class ReservationChambreRequest {

    private LocalDate dateDebut;

    private LocalDate dateFin;
    
    private List<UUID> chambreTrackingIds;
    
    private UUID clientTrackingId;
    
    private StatutReservationChambre statut;

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }


	public List<UUID> getChambreTrackingIds() {
		return chambreTrackingIds;
	}

	public void setChambreTrackingIds(List<UUID> chambreTrackingIds) {
		this.chambreTrackingIds = chambreTrackingIds;
	}

	public StatutReservationChambre getStatut() {
		return statut;
	}

	public UUID getClientTrackingId() {
		return clientTrackingId;
	}

	public void setClientTrackingId(UUID clientTrackingId) {
		this.clientTrackingId = clientTrackingId;
	}

	public void setStatut(StatutReservationChambre statut) {
		this.statut = statut;
	}
    
    
}

