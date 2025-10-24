package goreserve.app.entity;

import java.util.UUID;

import goreserve.app.enums.StatutEquipement;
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
public class EquipementHotel {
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
    
    @Column(nullable = false)
    private int quantite;
    
    @Enumerated(EnumType.STRING)
    private StatutEquipement statut = StatutEquipement.INACTIF;
    
    @Column(nullable = false)
    private String localisation;
    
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

	public int getQuantite() {
		return quantite;
	}

	public void setQuantite(int quantite) {
		this.quantite = quantite;
	}

	public StatutEquipement getStatut() {
		return statut;
	}

	public void setStatut(StatutEquipement statut) {
		this.statut = statut;
	}

	public String getLocalisation() {
		return localisation;
	}

	public void setLocalisation(String localisation) {
		this.localisation = localisation;
	}

	public Etablissement getEtablissement() {
		return etablissement;
	}

	public void setEtablissement(Etablissement etablissement) {
		this.etablissement = etablissement;
	}
    
    
}
