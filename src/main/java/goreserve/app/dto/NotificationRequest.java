package goreserve.app.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class NotificationRequest {
    private String titre;
    private String message;
    private boolean lu;
    private LocalDateTime dateEnvoi;
    private UUID utilisateur;
    
    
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
	public UUID getUtilisateur() {
		return utilisateur;
	}
	public void setUtilisateur(UUID utilisateur) {
		this.utilisateur = utilisateur;
	}
	

    
}
