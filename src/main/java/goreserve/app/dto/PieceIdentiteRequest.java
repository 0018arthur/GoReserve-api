package goreserve.app.dto;

import java.util.List;
import java.util.UUID;


public class PieceIdentiteRequest {
	
	
	private String typeDePieceIdentite;
	
	private String numeroDePieceIdentite;
	
	private List<String> imageUrls;
	
	private UUID utilisateurTrackingId;

	public String getTypeDePieceIdentite() {
		return typeDePieceIdentite;
	}

	public void setTypeDePieceIdentite(String typeDePieceIdentite) {
		this.typeDePieceIdentite = typeDePieceIdentite;
	}

	public String getNumeroDePieceIdentite() {
		return numeroDePieceIdentite;
	}

	public void setNumeroDePieceIdentite(String numeroDePieceIdentite) {
		this.numeroDePieceIdentite = numeroDePieceIdentite;
	}

	public List<String> getImageUrls() {
		return imageUrls;
	}

	public void setImageUrls(List<String> imageUrls) {
		this.imageUrls = imageUrls;
	}

	public UUID getUtilisateurTrackingId() {
		return utilisateurTrackingId;
	}

	public void setUtilisateurTrackingId(UUID utilisateurTrackingId) {
		this.utilisateurTrackingId = utilisateurTrackingId;
	}
	
	
	
}
