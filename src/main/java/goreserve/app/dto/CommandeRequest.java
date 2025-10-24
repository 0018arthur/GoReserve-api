package goreserve.app.dto;


import java.util.UUID;

import goreserve.app.enums.StatutCommande;

public class CommandeRequest {
    
    private UUID utilisateurTrackingId;
    
    private String adresseLivraison;
    
    private StatutCommande statut; 
    
    private String modePaiement;
    
    private UUID panierTrackingId;
    
    private double prixTotal;
    
    private UUID livreurTrackingId;

	public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}

	public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}

	public StatutCommande getStatut() {
        return statut;
    }

    public void setStatut(StatutCommande statut) {
        this.statut = statut;
    }

	public String getAdresseLivraison() {
		return adresseLivraison;
	}

	public void setAdresseLivraison(String adresseLivraison) {
		this.adresseLivraison = adresseLivraison;
	}

	public String getModePaiement() {
		return modePaiement;
	}

	public void setModePaiement(String modePaiement) {
		this.modePaiement = modePaiement;
	}

	public UUID getPanierTrackingId() {
		return panierTrackingId;
	}

	public void setPanierTrackingId(UUID panierTrackingId) {
		this.panierTrackingId = panierTrackingId;
	}
	public double getPrixTotal() {
		return prixTotal;
	}
	public void setPrixTotal(double prixTotal) {
		this.prixTotal = prixTotal;
	}

	public UUID getLivreurTrackingId() {
		return livreurTrackingId;
	}

	public void setLivreurTrackingId(UUID livreurTrackingId) {
		this.livreurTrackingId = livreurTrackingId;
	}
}
