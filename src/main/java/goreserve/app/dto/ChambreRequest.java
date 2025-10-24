package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.enums.EtatChambre;
import goreserve.app.enums.StatutChambre;

public class ChambreRequest {

    private int numero;
    private String type;
    private double prixParNuit;
    private double prixReservation;
    private int capacite;
    private String description;
    private double surface;
    private int etage;
    private String vue;
    private boolean wifi = false;

    private EtatChambre etat = EtatChambre.DISPONIBLE; 
    
    private StatutChambre statut = StatutChambre.INACTIF;

    private UUID etablissementTrackingId; 

    private List<String> imageUrls;

    // Getters & Setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrixParNuit() {
        return prixParNuit;
    }

    public void setPrixParNuit(double prixParNuit) {
        this.prixParNuit = prixParNuit;
    }

    public double getPrixReservation() {
		return prixReservation;
	}

	public void setPrixReservation(double prixReservation) {
		this.prixReservation = prixReservation;
	}

	public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public int getEtage() {
        return etage;
    }

    public void setEtage(int etage) {
        this.etage = etage;
    }

    public String getVue() {
        return vue;
    }

    public void setVue(String vue) {
        this.vue = vue;
    }

    public boolean isWifi() {
        return wifi;
    }

    public void setWifi(boolean wifi) {
        this.wifi = wifi;
    }

    public EtatChambre getEtat() {
        return etat;
    }

    public void setEtat(EtatChambre etat) {
        this.etat = etat;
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

	public StatutChambre getStatut() {
		return statut;
	}

	public void setStatut(StatutChambre statut) {
		this.statut = statut;
	}
    
    
}
