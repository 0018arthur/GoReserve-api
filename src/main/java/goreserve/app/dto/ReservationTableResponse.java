package goreserve.app.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import goreserve.app.entity.TableRestaurant;
import goreserve.app.enums.StatutReservationTable;

public class ReservationTableResponse {

    private UUID trackingId;

    private LocalDate date;
    private LocalTime heure;
    private StatutReservationTable statut;

    private String nomClient;
    private String prenomClient;

    private List<TableRestaurant> tablesRestaurant;
    
    private int nombreDePersonnes;

    public UUID getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }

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

	public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getPrenomClient() {
        return prenomClient;
    }

    public void setPrenomClient(String prenomClient) {
        this.prenomClient = prenomClient;
    }

	public List<TableRestaurant> getTablesRestaurant() {
		return tablesRestaurant;
	}

	public void setTablesRestaurant(List<TableRestaurant> tablesRestaurant) {
		this.tablesRestaurant = tablesRestaurant;
	}

	public int getNombreDePersonnes() {
		return nombreDePersonnes;
	}

	public void setNombreDePersonnes(int nombreDePersonnes) {
		this.nombreDePersonnes = nombreDePersonnes;
	}
    
    
}
