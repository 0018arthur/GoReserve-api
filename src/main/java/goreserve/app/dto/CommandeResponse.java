package goreserve.app.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import goreserve.app.entity.Menu;
import goreserve.app.enums.StatutCommande;

public class CommandeResponse {

    private UUID trackingId;

    private LocalDateTime dateHeureCommande;
    
    private String adresseLivraison;

    private StatutCommande statut;

    private String nomUtilisateur;
    
    private String modePaiement;
    
    private UUID utilisateurTrackingId;

    private String prenomUtilisateur;
    
    private double prixTotal;

    private UUID panierTrackingId;
    
    private UUID livreurTrackingId;
    
    private String nomLivreur;
    
    private String prenomLivreur;
    
    private String telephoneLivreur;

    public UUID getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }

    public LocalDateTime getDateHeureCommande() {
        return dateHeureCommande;
    }

    public void setDateHeureCommande(LocalDateTime dateHeureCommande) {
        this.dateHeureCommande = dateHeureCommande;
    }

    public StatutCommande getStatut() {
        return statut;
    }

    public void setStatut(StatutCommande statut) {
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

	public String getAdresseLivraison() {
		return adresseLivraison;
	}

	public void setAdresseLivraison(String adresseLivraison) {
		this.adresseLivraison = adresseLivraison;
	}
	
	public double getPrixTotal() {
		return prixTotal;
	}
	public void setPrixTotal(double prixTotal) {
		this.prixTotal = prixTotal;
	}
	public UUID getPanierTrackingId() {
		return panierTrackingId;
	}
	public void setPanierTrackingId(UUID panierTrackingId) {
		this.panierTrackingId = panierTrackingId;
	}
	
	public String getModePaiement() {
		return modePaiement;
	}
	public void setModePaiement(String modePaiement) {
		this.modePaiement = modePaiement;
	}
	public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}
	public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}
	public UUID getLivreurTrackingId() {
		return livreurTrackingId;
	}
	public void setLivreurTrackingId(UUID livreurTrackingId) {
		this.livreurTrackingId = livreurTrackingId;
	}
	public String getNomLivreur() {
		return nomLivreur;
	}
	public void setNomLivreur(String nomLivreur) {
		this.nomLivreur = nomLivreur;
	}
	public String getPrenomLivreur() {
		return prenomLivreur;
	}
	public void setPrenomLivreur(String prenomLivreur) {
		this.prenomLivreur = prenomLivreur;
	}
	public String getTelephoneLivreur() {
		return telephoneLivreur;
	}
	public void setTelephoneLivreur(String telephoneLivreur) {
		this.telephoneLivreur = telephoneLivreur;
	}
}

