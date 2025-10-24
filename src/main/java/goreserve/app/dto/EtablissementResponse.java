package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.enums.TypeEtablissement;

public class EtablissementResponse {

    private UUID trackingId;

    private String nom;
    private TypeEtablissement type;
    private String categorie;
    private String localisation;
    private String contact;

    private String nomGerant;
    private String prenomGerant;
    private UUID tTrackingId;

    private List<String> imagesEtablissement;
    private List<String> imagesLicenceExploitation;
    
    private boolean reservationTable;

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

    public TypeEtablissement getType() {
        return type;
    }

    public void setType(TypeEtablissement type) {
        this.type = type;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getNomGerant() {
        return nomGerant;
    }

    public void setNomGerant(String nomGerant) {
        this.nomGerant = nomGerant;
    }

    public String getPrenomGerant() {
        return prenomGerant;
    }

    public void setPrenomGerant(String prenomGerant) {
        this.prenomGerant = prenomGerant;
    }

    public List<String> getImagesEtablissement() {
        return imagesEtablissement;
    }

    public void setImagesEtablissement(List<String> imagesEtablissement) {
        this.imagesEtablissement = imagesEtablissement;
    }

    public List<String> getImagesLicenceExploitation() {
        return imagesLicenceExploitation;
    }

    public void setImagesLicenceExploitation(List<String> imagesLicenceExploitation) {
        this.imagesLicenceExploitation = imagesLicenceExploitation;
    }

	public boolean isReservationTable() {
		return reservationTable;
	}

	public void setReservationTable(boolean reservationTable) {
		this.reservationTable = reservationTable;
	}
	public UUID getGerantTrackingId() {
		return tTrackingId;
	}
	public void setGerantTrackingId(UUID gerantTrackingId) {
		this.tTrackingId = gerantTrackingId;
	}
}

