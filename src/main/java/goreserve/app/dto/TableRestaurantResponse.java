package goreserve.app.dto;

import java.util.UUID;

import goreserve.app.enums.EtatTable;

public class TableRestaurantResponse {

    private UUID trackingId;

    private int numero;
    private int capacite;
    private EtatTable etat;

    private String nomEtablissement;
    private String localisationEtablissement;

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

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public EtatTable getEtat() {
        return etat;
    }

    public void setEtat(EtatTable etat) {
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
}
