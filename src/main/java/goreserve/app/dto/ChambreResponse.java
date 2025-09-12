package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.enums.EtatChambre;

public class ChambreResponse {

    private UUID trackingId;

    private int numero;
    private String type;
    private double prixParNuit;
    private EtatChambre etat;

    
    private String nomEtablissement;
    private String localisationEtablissement;

   
    private List<String> images;

    public UUID getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }
    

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

    public EtatChambre getEtat() {
        return etat;
    }

    public void setEtat(EtatChambre etat) {
        this.etat = etat;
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

