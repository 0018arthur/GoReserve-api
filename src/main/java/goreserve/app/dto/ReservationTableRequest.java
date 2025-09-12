package goreserve.app.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import goreserve.app.enums.StatutReservationTable;

public class ReservationTableRequest {

    private LocalDate date;
    private LocalTime heure;
    private int nombreDePersonnes;
    private StatutReservationTable statut;

    private UUID clientTrackingId;  
      
    private List<UUID> tableTrackingIds;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getHeure() {
        return heure;
    }

    public void setHeure(LocalTime heure) {
        this.heure = heure;
    }

    public StatutReservationTable getStatut() {
		return statut;
	}

	public void setStatut(StatutReservationTable statut) {
		this.statut = statut;
	}

	public UUID getClientTrackingId() {
        return clientTrackingId;
    }

    public void setClientTrackingId(UUID clientTrackingId) {
        this.clientTrackingId = clientTrackingId;
    }

	public List<UUID> getTableTrackingIds() {
		return tableTrackingIds;
	}

	public void setTableTrackingIds(List<UUID> tableTrackingIds) {
		this.tableTrackingIds = tableTrackingIds;
	}

	public int getNombreDePersonnes() {
		return nombreDePersonnes;
	}

	public void setNombreDePersonnes(int nombreDePersonnes) {
		this.nombreDePersonnes = nombreDePersonnes;
	}
	
	
    
}
