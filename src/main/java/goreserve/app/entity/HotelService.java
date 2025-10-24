package goreserve.app.entity;

import java.util.UUID;

import goreserve.app.enums.DisponibiliteService;
import goreserve.app.enums.StatutService;
import goreserve.app.enums.TypePrixService;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class HotelService {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID trackingId;
    
    @Column(nullable = false)
    private String nom;
    
    @Column(nullable = false)
    private String categorie;
    
    @Column(nullable = false)
    private String description;
    
    @Enumerated(EnumType.STRING)
    private TypePrixService typePrix = TypePrixService.PAYANT;
    
    @Column(nullable = false)
    private double prix;
    
    private String duree;
    
    @Enumerated(EnumType.STRING)
    private DisponibiliteService disponibilite = DisponibiliteService.HEURES_OUVERTURE;
    
    @Enumerated(EnumType.STRING)
    private StatutService statut = StatutService.INACTIF;
    
    @Column(nullable = false)
    private boolean reservationRequise = false;
    
    @ManyToOne
    @JoinColumn(name = "etablissement_id")
    private Etablissement etablissement;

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

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getCategorie() {
		return categorie;
	}

	public void setCategorie(String categorie) {
		this.categorie = categorie;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public TypePrixService getTypePrix() {
		return typePrix;
	}

	public void setTypePrix(TypePrixService typePrix) {
		this.typePrix = typePrix;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	public String getDuree() {
		return duree;
	}

	public void setDuree(String duree) {
		this.duree = duree;
	}

	public DisponibiliteService getDisponibilite() {
		return disponibilite;
	}

	public void setDisponibilite(DisponibiliteService disponibilite) {
		this.disponibilite = disponibilite;
	}

	public StatutService getStatut() {
		return statut;
	}

	public void setStatut(StatutService statut) {
		this.statut = statut;
	}

	public boolean isReservationRequise() {
		return reservationRequise;
	}

	public void setReservationRequise(boolean reservationRequise) {
		this.reservationRequise = reservationRequise;
	}

	public Etablissement getEtablissement() {
		return etablissement;
	}

	public void setEtablissement(Etablissement etablissement) {
		this.etablissement = etablissement;
	}
    
    
    
}
