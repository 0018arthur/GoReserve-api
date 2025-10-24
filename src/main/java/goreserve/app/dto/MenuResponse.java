package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.enums.EtatMenu;
import goreserve.app.enums.StatutMenu;

public class MenuResponse {

    private UUID trackingId;

    private String nom;
    private String categorie; 
    private String description;
    private double prix;
    private String tempsPreparation;
	    
	private EtatMenu etat;

	private StatutMenu statut;
	    
	private boolean special;

    private UUID etablissementTrackingId; 
    private String nomEtablissement;
    private String localisationEtablissement;

    private List<String> images;

    public UUID getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }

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
		return special;
	}

	public void setSpecial(boolean special) {
		this.special = special;
	}

	public UUID getEtablissementTrackingId() {
		return etablissementTrackingId;
	}

	public void setEtablissementTrackingId(UUID etablissementTrackingId) {
		this.etablissementTrackingId = etablissementTrackingId;
	}

	public String getNomEtablissement() {
		return nomEtablissement;
	}

	public void setNomEtablissement(String nomEtablissement) {
		this.nomEtablissement = nomEtablissement;
	}

	public String getLocalisationEtablissement() {
		return localisationEtablissement;
	}

	public void setLocalisationEtablissement(String localisationEtablissement) {
		this.localisationEtablissement = localisationEtablissement;
	}

	public List<String> getImages() {
		return images;
	}

	public void setImages(List<String> images) {
		this.images = images;
	}

    
}

