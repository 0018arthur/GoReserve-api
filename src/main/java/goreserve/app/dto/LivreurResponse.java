package goreserve.app.dto;

import java.util.UUID;

public class LivreurResponse {

    private UUID trackingId;

    private String moyenTransport;
    private String matriculeVehicule;
    private boolean disponibilite;

    private String nomUtilisateur;
    private String prenomUtilisateur;
    private UUID utilisateurTrackingId;


    public UUID getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(UUID trackingId) {
        this.trackingId = trackingId;
    }

    public String getMoyenTransport() {
        return moyenTransport;
    }

    public void setMoyenTransport(String moyenTransport) {
        this.moyenTransport = moyenTransport;
    }

    public String getMatriculeVehicule() {
        return matriculeVehicule;
    }

    public void setMatriculeVehicule(String matriculeVehicule) {
        this.matriculeVehicule = matriculeVehicule;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getPrenomUtilisateur() {
        return prenomUtilisateur;
    }

    public void setPrenomUtilisateur(String prenomUtilisateur) {
        this.prenomUtilisateur = prenomUtilisateur;
    }

	public boolean isDisponibilite() {
		return disponibilite;
	}

	public void setDisponibilite(boolean disponibilite) {
		this.disponibilite = disponibilite;
	}
    
    public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}
    public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}

}

