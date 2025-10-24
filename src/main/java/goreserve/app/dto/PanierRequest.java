package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.entity.PanierItem;

public class PanierRequest {
	
	private List<PanierItem> items;
	
	private double montantTotal;
	
	private UUID utilisateurTrackingId;
	
	public PanierRequest() {
		
	}

	public List<PanierItem> getItems() {
		return items;
	}

	public void setItems(List<PanierItem> items) {
		this.items = items;
	}

	public double getMontantTotal() {
		return montantTotal;
	}

	public void setMontantTotal(double montantTotal) {
		this.montantTotal = montantTotal;
	}

	public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}

	public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}

	
	
	
}
