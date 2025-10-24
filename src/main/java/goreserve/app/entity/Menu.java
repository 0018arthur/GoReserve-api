package goreserve.app.entity;

import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import goreserve.app.enums.StatutMenu;
import goreserve.app.enums.EtatMenu;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Menu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID trackingId;
    
    @Column(nullable = false)
    private String nom;
    
    @Column(nullable = false)
    private String categorie; 

    @Column(nullable = false, length = 1000)
    private String description;
    
    @Column(nullable = false)
    private double prix;
    
    @Column(nullable = false)
    private String tempsPreparation;
    
    @Enumerated(EnumType.STRING)
    private EtatMenu etat = EtatMenu.DISPONIBLE;
    
    @Enumerated(EnumType.STRING)
    private StatutMenu statut = StatutMenu.INACTIF;
    
    @Column(nullable = false)
    private boolean special = false;

    @ManyToOne
    @JoinColumn(name = "etablissement_id")
    private Etablissement etablissement;
    
    @JsonManagedReference
    @OneToMany(mappedBy = "menu", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImageMenu> images;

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

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	public String getTempsPreparation() {
		return tempsPreparation;
	}

	public void setTempsPreparation(String tempsPreparation) {
		this.tempsPreparation = tempsPreparation;
	}

	public EtatMenu getEtat() {
		return etat;
	}

	public void setEtat(EtatMenu etat) {
		this.etat = etat;
	}

	public StatutMenu getStatut() {
		return statut;
	}

	public void setStatut(StatutMenu statut) {
		this.statut = statut;
	}

	public boolean isSpecial() {
		return special;
	}

	public void setSpecial(boolean special) {
		this.special = special;
	}

	public Etablissement getEtablissement() {
		return etablissement;
	}

	public void setEtablissement(Etablissement etablissement) {
		this.etablissement = etablissement;
	}

	public List<ImageMenu> getImages() {
		return images;
	}

	public void setImages(List<ImageMenu> images) {
		this.images = images;
	}

	
    
    
}

