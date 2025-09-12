package goreserve.app.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;


@Entity
public class PieceIdentite {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private UUID trackingId;
	
	@Column(nullable = false)
	private String typeDePieceIdentite;
	
	@Column(nullable=false)
	private String numeroDePieceIdentite;
	
    @Column(nullable=false)
	@JsonManagedReference
	@OneToMany(mappedBy = "pieceIdentite", cascade = CascadeType.ALL)
	private List<ImagePieceIdentite> imagesPieceIdentite = new ArrayList<>();
    
    
    @OneToOne
	@JoinColumn(name="utilisateurId")
	private Utilisateur utilisateur;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public List<ImagePieceIdentite> getImagesPieceIdentite() {
		return imagesPieceIdentite;
	}

	public void setImagesPieceIdentite(List<ImagePieceIdentite> imagesPieceIdentite) {
		this.imagesPieceIdentite = imagesPieceIdentite;
	}

	public Utilisateur getUtilisateur() {
		return utilisateur;
	}

	public void setUtilisateur(Utilisateur utilisateur) {
		this.utilisateur = utilisateur;
	}
	

}
