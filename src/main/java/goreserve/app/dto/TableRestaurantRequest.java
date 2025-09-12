package goreserve.app.dto;

import java.util.UUID;

import goreserve.app.enums.EtatTable;

public class TableRestaurantRequest {

    private int numero;
    private int capacite;
    private EtatTable etat;

    private UUID etablissementTrackingId;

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

    public UUID getEtablissementTrackingId() {
        return etablissementTrackingId;
    }

    public void setEtablissementTrackingId(UUID etablissementTrackingId) {
        this.etablissementTrackingId = etablissementTrackingId;
    }
}
