package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.enums.EtatMenu;
import goreserve.app.enums.StatutMenu;

public class MenuRequest {

    private String nom;
    private String categorie; 
    private String description;
    private double prix;
    private String tempsPreparation;
	    
	private EtatMenu etat = EtatMenu.DISPONIBLE;

	private StatutMenu statut = StatutMenu.INACTIF;
	    
	private boolean Special = false;

    private UUID etablissementTrackingId; 

    private List<String> imageUrls;

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getCategorie() {
		return categorie;
	}

	public void setCategorie(String categorie) {
		this.categorie = categorie;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	public String getTempsPreparation() {
		return tempsPreparation;
	}

	public void setTempsPreparation(String tempsPreparation) {
		this.tempsPreparation = tempsPreparation;
	}

	public EtatMenu getEtat() {
		return etat;
	}

	public void setEtat(EtatMenu etat) {
		this.etat = etat;
	}

	public StatutMenu getStatut() {
		return statut;
	}

	public void setStatut(StatutMenu statut) {
		this.statut = statut;
	}

	public boolean isSpecial() {
		return Special;
	}

	public void setSpecial(boolean Special) {
		this.Special = Special;
	}

	public UUID getEtablissementTrackingId() {
		return etablissementTrackingId;
	}

	public void setEtablissementTrackingId(UUID etablissementTrackingId) {
		this.etablissementTrackingId = etablissementTrackingId;
	}

	public List<String> getImageUrls() {
		return imageUrls;
	}

	public void setImageUrls(List<String> imageUrls) {
		this.imageUrls = imageUrls;
	}

    
}
