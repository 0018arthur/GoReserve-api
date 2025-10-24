package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.entity.PanierItem;

public class PanierResponse {
	
	private UUID trackingId;
	
	private List<PanierItem> items;
	
	private double montantTotal;
	
	private String utilisateurEmail;

	
	public PanierResponse() {
		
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

	public String getUtilisateurEmail() {
		return utilisateurEmail;
	}

	public void setUtilisateurEmail(String utilisateurEmail) {
		this.utilisateurEmail = utilisateurEmail;
	}

	public UUID getTrackingId() {
		return trackingId;
	}

	public void setTrackingId(UUID trackingId) {
		this.trackingId = trackingId;
	}

	
	
	
}
