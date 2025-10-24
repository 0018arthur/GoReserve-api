package goreserve.app.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import goreserve.app.enums.StatutReservationChambre;

public class ReservationChambreResponse {

    private UUID trackingId;

    // Dates et heures
    private LocalDate dateArrivee;
    private LocalDate dateDepart;
    private String heureArrivee;
    private String heureDepart;

    // Infos invités
    private int nombreAdultes;
    private int nombreEnfants;

    // Infos client
    private String nomComplet;
    private String email;
    private String telephone;

    // Paiement et réservation
    private String moyenPaiement;
    private String commentaires;
    private double total;
    private int nombreNuits;
    private Double montantPayeEnLigne;
    private Double montantAPayerALArrivee;
    
    private String qrCode;

    private StatutReservationChambre statut;

    // Relations
    private String nomUtilisateur;     
    private String prenomUtilisateur;   
    private UUID chambreId;
    private UUID utilisateurTrackingId;
    private String typeChambre;
    private int numeroChambre;
    private UUID etablissementTrackingId;
    private String etablissementNom;
    
    private List<String> imagesChambre;
    // Services liés
    private List<ServiceReservationChambreResponse> services;

    // Getters & Setters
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

    public UUID getChambreId() {
		return chambreId;
	}

	public void setChambreId(UUID chambreId) {
		this.chambreId = chambreId;
	}

	public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}

	public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}

	public List<ServiceReservationChambreResponse> getServices() {
        return services;
    }

    public void setServices(List<ServiceReservationChambreResponse> services) {
        this.services = services;
    }

	public String getQrCode() {
		return qrCode;
	}

	public void setQrCode(String qrCode) {
		this.qrCode = qrCode;
	}

	public String getTypeChambre() {
		return typeChambre;
	}

	public void setTypeChambre(String typeChambre) {
		this.typeChambre = typeChambre;
	}

	public int getNumeroChambre() {
		return numeroChambre;
	}

	public void setNumeroChambre(int numeroChambre) {
		this.numeroChambre = numeroChambre;
	}

	public List<String> getImagesChambre() {
		return imagesChambre;
	}

	public void setImagesChambre(List<String> imagesChambre) {
		this.imagesChambre = imagesChambre;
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
