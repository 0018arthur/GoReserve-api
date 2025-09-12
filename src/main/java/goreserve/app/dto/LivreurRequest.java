package goreserve.app.dto;

import java.util.UUID;

public class LivreurRequest {

    private String moyenTransport;
    private String matriculeVehicule;
    private boolean disponibilite;

    private UUID utilisateurTrackingId;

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

    public UUID getUtilisateurTrackingId() {
        return utilisateurTrackingId;
    }

    public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
        this.utilisateurTrackingId = utilisateurTrackingId;
    }

	public boolean isDisponibilite() {
		return disponibilite;
	}

	public void setDisponibilite(boolean disponibilite) {
		this.disponibilite = disponibilite;
	}
    
    
}
