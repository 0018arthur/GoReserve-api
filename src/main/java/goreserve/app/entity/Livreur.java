package goreserve.app.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Livreur {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private UUID trackingId;
	
	@Column(nullable = false)
    String moyenTransport; 
	
	@Column(nullable = false)
    String matriculeVehicule;
	
	@Column(nullable = false)
    boolean disponibilite = false;

	@OneToOne
	@JoinColumn(name="utilisateurId")
    Utilisateur utilisateur;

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

	public Utilisateur getUtilisateur() {
		return utilisateur;
	}

	public void setUtilisateur(Utilisateur utilisateur) {
		this.utilisateur = utilisateur;
	}

	public boolean isDisponibilite() {
		return disponibilite;
	}

	public void setDisponibilite(boolean disponibilite) {
		this.disponibilite = disponibilite;
	}
	
	
}

