package goreserve.app.dto;


import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import goreserve.app.entity.Chambre;
import goreserve.app.enums.StatutReservationChambre;

public class ReservationChambreResponse {

    private UUID trackingId;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private StatutReservationChambre statut;
    
    private String nomUtilisateur;
    
    private String prenomUtilisateur;

    private List<Chambre> chambres; 

    public UUID getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }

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
    
    
    public StatutReservationChambre getStatut() {
		return statut;
	}

	public void setStatut(StatutReservationChambre statut) {
		this.statut = statut;
	}

	public String getNomUtilisateur() {
		return nomUtilisateur;
	}

	public void setNomUtilisateur(String nomUtilisateur) {
		this.nomUtilisateur = nomUtilisateur;
	}

	public String getPrenomUtilisateur() {
		return prenomUtilisateur;
	}

	public void setPrenomUtilisateur(String prenomUtilisateur) {
		this.prenomUtilisateur = prenomUtilisateur;
	}

	public List<Chambre> getChambres() {
		return chambres;
	}

	public void setChambres(List<Chambre> chambres) {
		this.chambres = chambres;
	}

	
}

