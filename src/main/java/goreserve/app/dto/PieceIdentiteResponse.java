package goreserve.app.dto;

import java.util.List;
import java.util.UUID;

public class PieceIdentiteResponse {
	
	private UUID trackingId;
	
	private String typeDePieceIdentite;
	
	private String numeroDePieceIdentite;
	
	private List<String> imageUrls;

	public UUID getTrackingId() {
		return trackingId;
	}

	public void setTrackingId(UUID trackingId) {
		this.trackingId = trackingId;
	}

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
	
	

}
