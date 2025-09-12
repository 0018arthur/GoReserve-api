package goreserve.app.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ImagePieceIdentite {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String url;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "pieceIdentite_id")
	@JsonBackReference
	private PieceIdentite pieceIdentite;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public PieceIdentite getPieceIdentite() {
		return pieceIdentite;
	}

	public void setPieceIdentite(PieceIdentite pieceIdentite) {
		this.pieceIdentite = pieceIdentite;
	}

	

	
	
	
}
