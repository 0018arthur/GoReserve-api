package goreserve.app.dto;


import java.util.List;
import java.util.UUID;

import goreserve.app.enums.StatutCommande;

public class CommandeRequest {

    private List<Long> menuIds; 
    
    private double prixTotal;
    
    private UUID utilisateurTrackingId;
    
    private StatutCommande statut; 

    public List<Long> getMenuIds() {
        return menuIds;
    }

    public void setMenuIds(List<Long> menuIds) {
        this.menuIds = menuIds;
    }

    public double getPrixTotal() {
		return prixTotal;
	}

	public void setPrixTotal(double prixTotal) {
		this.prixTotal = prixTotal;
	}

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
}
