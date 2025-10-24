package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

import goreserve.app.enums.TypeEtablissement;

public class EtablissementRequest {

    private String nom;
    private TypeEtablissement type;
    private String categorie;
    private String localisation;
    private String contact;

    private UUID gerantTrackingId; 

    private List<String> imageEtablissementUrls;           
    private List<String> imageLicenceExploitationUrls; 
    
    private boolean reservationTable;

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

    public UUID getGerantTrackingId() {
        return gerantTrackingId;
    }

    public void setGerantTrackingId(UUID gerantTrackingId) {
        this.gerantTrackingId = gerantTrackingId;
    }

    public List<String> getImageEtablissementUrls() {
        return imageEtablissementUrls;
    }

    public void setImageEtablissementUrls(List<String> imageEtablissementUrls) {
        this.imageEtablissementUrls = imageEtablissementUrls;
    }

    public List<String> getImageLicenceExploitationUrls() {
        return imageLicenceExploitationUrls;
    }

    public void setImageLicenceExploitationUrls(List<String> imageLicenceExploitationUrls) {
        this.imageLicenceExploitationUrls = imageLicenceExploitationUrls;
    }

	public boolean isReservationTable() {
		return reservationTable;
	}

	public void setReservationTable(boolean reservationTable) {
		this.reservationTable = reservationTable;
	}
    
}

