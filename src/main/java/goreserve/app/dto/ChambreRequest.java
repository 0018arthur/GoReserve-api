package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.enums.EtatChambre;

public class ChambreRequest {

    private int numero;
    private String type;
    private double prixParNuit;
    private EtatChambre etat; 

    private UUID etablissementTrackingId; 

    private List<String> imageUrls; 

    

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

