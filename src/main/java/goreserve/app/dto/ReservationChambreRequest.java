package goreserve.app.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import goreserve.app.enums.StatutReservationChambre;

public class ReservationChambreRequest {

    // Dates de séjour
    private LocalDate dateArrivee;
    private LocalDate dateDepart;
    private String heureArrivee;
    private String heureDepart;

    // Informations sur les invités
    private int nombreAdultes;
    private int nombreEnfants;

    // Informations du client
    private UUID utilisateurTrackingId;
	private String nomComplet;
    private String email;
    private String telephone;

    // Informations de réservation
    private UUID chambreId;
    private String moyenPaiement;
    private String commentaires;

    // Services sélectionnés
    private List<ServiceReservationChambreRequest> services;

    // Calculs et paiements
    private double total;
    private int nombreNuits;
    private Double montantPayeEnLigne;
    private Double montantAPayerALArrivee;

    // Statut de la réservation
    private StatutReservationChambre statut;

	public LocalDate getDateArrivee() {
		return dateArrivee;
	}

	public void setDateArrivee(LocalDate dateArrivee) {
		this.dateArrivee = dateArrivee;
	}

	public LocalDate getDateDepart() {
		return dateDepart;
	}

	public void setDateDepart(LocalDate dateDepart) {
		this.dateDepart = dateDepart;
	}

	public String getHeureArrivee() {
		return heureArrivee;
	}

	public void setHeureArrivee(String heureArrivee) {
		this.heureArrivee = heureArrivee;
	}

	public String getHeureDepart() {
		return heureDepart;
	}

	public void setHeureDepart(String heureDepart) {
		this.heureDepart = heureDepart;
	}

	public int getNombreAdultes() {
		return nombreAdultes;
	}

	public void setNombreAdultes(int nombreAdultes) {
		this.nombreAdultes = nombreAdultes;
	}

	public int getNombreEnfants() {
		return nombreEnfants;
	}

	public void setNombreEnfants(int nombreEnfants) {
		this.nombreEnfants = nombreEnfants;
	}

	public String getNomComplet() {
		return nomComplet;
	}

	public void setNomComplet(String nomComplet) {
		this.nomComplet = nomComplet;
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

	public UUID getChambreId() {
		return chambreId;
	}

	public void setChambreId(UUID chambreId) {
		this.chambreId = chambreId;
	}

	public String getMoyenPaiement() {
		return moyenPaiement;
	}

	public void setMoyenPaiement(String moyenPaiement) {
		this.moyenPaiement = moyenPaiement;
	}

	public String getCommentaires() {
		return commentaires;
	}

	public void setCommentaires(String commentaires) {
		this.commentaires = commentaires;
	}

	public List<ServiceReservationChambreRequest> getServices() {
		return services;
	}

	public void setServices(List<ServiceReservationChambreRequest> services) {
		this.services = services;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public int getNombreNuits() {
		return nombreNuits;
	}

	public void setNombreNuits(int nombreNuits) {
		this.nombreNuits = nombreNuits;
	}

	public Double getMontantPayeEnLigne() {
		return montantPayeEnLigne;
	}

	public void setMontantPayeEnLigne(Double montantPayeEnLigne) {
		this.montantPayeEnLigne = montantPayeEnLigne;
	}

	public Double getMontantAPayerALArrivee() {
		return montantAPayerALArrivee;
	}

	public void setMontantAPayerALArrivee(Double montantAPayerALArrivee) {
		this.montantAPayerALArrivee = montantAPayerALArrivee;
	}

	public StatutReservationChambre getStatut() {
		return statut;
	}

	public void setStatut(StatutReservationChambre statut) {
		this.statut = statut;
	}
    
	public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}

	public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}
    
}