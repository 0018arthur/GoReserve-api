package goreserve.app.entity;

import java.util.UUID;

import goreserve.app.enums.PrioritePolitiqueEtablissement;
import goreserve.app.enums.StatutPolitiqueEtablissement;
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
public class PolitiqueHotel {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID trackingId;
    
    @Column(nullable = false)
    private String titre;
    
    @Column(nullable = false)
    private String categorie; 
    
    @Column(nullable = false)
    private String description;
    
    @Column(nullable = false)
    private String contenu;
    
    @Enumerated(EnumType.STRING)
    private PrioritePolitiqueEtablissement priorite = PrioritePolitiqueEtablissement.MOYENNE;
    
    @Column(nullable = false)
    private String applicableA;
    
    private String dateEffet;
    
    private String dateExpiration; 
    
    @Enumerated(EnumType.STRING)
    private StatutPolitiqueEtablissement statut = StatutPolitiqueEtablissement.INACTIF; 
	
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

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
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

	public String getContenu() {
		return contenu;
	}

	public void setContenu(String contenu) {
		this.contenu = contenu;
	}

	public PrioritePolitiqueEtablissement getPriorite() {
		return priorite;
	}

	public void setPriorite(PrioritePolitiqueEtablissement priorite) {
		this.priorite = priorite;
	}

	public String getApplicableA() {
		return applicableA;
	}

	public void setApplicableA(String applicableA) {
		this.applicableA = applicableA;
	}

	public String getDateEffet() {
		return dateEffet;
	}

	public void setDateEffet(String dateEffet) {
		this.dateEffet = dateEffet;
	}

	public String getDateExpiration() {
		return dateExpiration;
	}

	public void setDateExpiration(String dateExpiration) {
		this.dateExpiration = dateExpiration;
	}

	public StatutPolitiqueEtablissement getStatut() {
		return statut;
	}

	public void setStatut(StatutPolitiqueEtablissement statut) {
		this.statut = statut;
	}

	public Etablissement getEtablissement() {
		return etablissement;
	}

	public void setEtablissement(Etablissement etablissement) {
		this.etablissement = etablissement;
	}
    
    
}
