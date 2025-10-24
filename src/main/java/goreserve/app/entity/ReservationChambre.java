package goreserve.app.entity;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import goreserve.app.enums.StatutReservationChambre;
import jakarta.persistence.*;

@Entity
public class ReservationChambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private UUID trackingId;

    // Dates de séjour
    private LocalDate dateArrivee;
    private LocalDate dateDepart;
    private String heureArrivee;
    private String heureDepart;

    // Informations sur les invités
    private int nombreAdultes;
    private int nombreEnfants;

    // Informations du client
    private String nomComplet;
    private String email;
    private String telephone;

    // Informations de réservation
    private String moyenPaiement;

    @Column(nullable = true,length = 900)
    private String commentaires;

    // Calculs et paiements
    private double total;
    private int nombreNuits;
    private Double montantPayeEnLigne;
    private Double montantAPayerALArrivee;
    
    @Column(columnDefinition = "TEXT")
    private String qrCode;


    @Enumerated(EnumType.STRING)
    private StatutReservationChambre statut = StatutReservationChambre.CONFIRMEE;

    // Relations
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Utilisateur client;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "chambre_id", nullable = false)
    private Chambre chambre;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UUID getTrackingId() {
		return trackingId;
	}

	public void setTrackingId(UUID trackingId) {
		this.trackingId = trackingId;
	}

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

	public Utilisateur getClient() {
		return client;
	}

	public void setClient(Utilisateur client) {
		this.client = client;
	}

	public Chambre getChambre() {
		return chambre;
	}

	public void setChambre(Chambre chambre) {
		this.chambre = chambre;
	}

	public String getQrCode() {
		return qrCode;
	}

	public void setQrCode(String qrCode) {
		this.qrCode = qrCode;
	}

    
}