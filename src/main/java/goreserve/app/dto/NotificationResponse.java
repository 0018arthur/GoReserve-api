package goreserve.app.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class NotificationResponse {
	
    private UUID trackingId;
    private String titre;
    private String message;
    private boolean lu;
    private LocalDateTime dateEnvoi;
    private UUID utilisateurTrackingId;

    
    
	public UUID getTrackingId() {
		return trackingId;
	}
	public void setTrackingId(UUID trackingId) {
		this.trackingId = trackingId;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isLu() {
		return lu;
	}
	public void setLu(boolean lu) {
		this.lu = lu;
	}
	public LocalDateTime getDateEnvoi() {
		return dateEnvoi;
	}
	public void setDateEnvoi(LocalDateTime dateEnvoi) {
		this.dateEnvoi = dateEnvoi;
	}
	public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}
	public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}
	
	


}
