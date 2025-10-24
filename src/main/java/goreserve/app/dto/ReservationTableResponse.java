package goreserve.app.dto;

import java.time.LocalDate;
import java.util.UUID;

import goreserve.app.enums.StatutReservationTable;

public class ReservationTableResponse {

    private UUID trackingId;

    private LocalDate dateReservation;
    private String heureReservation;
    private int nombrePersonnes;

    private String nomClient;
    private String email;
    private String telephone;

    private StatutReservationTable statut;

    private UUID utilisateurTrackingId;
    private UUID etablissementTrackingId;
    private String etablissementNom;
	public UUID getTrackingId() {
		return trackingId;
	}
	public void setTrackingId(UUID trackingId) {
		this.trackingId = trackingId;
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
	public int getNombrePersonnes() {
		return nombrePersonnes;
	}
	public void setNombrePersonnes(int nombrePersonnes) {
		this.nombrePersonnes = nombrePersonnes;
	}
	public String getNomClient() {
		return nomClient;
	}
	public void setNomClient(String nomClient) {
		this.nomClient = nomClient;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public StatutReservationTable getStatut() {
		return statut;
	}
	public void setStatut(StatutReservationTable statut) {
		this.statut = statut;
	}
	public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}
	public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}
	public UUID getEtablissementTrackingId() {
		return etablissementTrackingId;
	}
	public void setEtablissementTrackingId(UUID etablissementTrackingId) {
		this.etablissementTrackingId = etablissementTrackingId;
	}
	public String getEtablissementNom() {
		return etablissementNom;
	}
	public void setEtablissementNom(String etablissementNom) {
		this.etablissementNom = etablissementNom;
	}

    

}
