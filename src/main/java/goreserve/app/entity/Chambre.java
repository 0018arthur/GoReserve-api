package goreserve.app.entity;

import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import goreserve.app.enums.EtatChambre;
import jakarta.persistence.CascadeType;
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
public class Chambre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID trackingId;

    private int numero;
    private String type;
    private double prixParNuit;
    
    @Enumerated(EnumType.STRING)
    private EtatChambre etat = EtatChambre.DISPONIBLE;


    @ManyToOne
    @JoinColumn(name = "etablissement_id")
    private Etablissement etablissement;
    
    @JsonManagedReference
    @OneToMany(mappedBy = "chambre", cascade = CascadeType.ALL)
    private List<ImageChambre> images;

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

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getPrixParNuit() {
		return prixParNuit;
	}

	public void setPrixParNuit(double prixParNuit) {
		this.prixParNuit = prixParNuit;
	}

	public EtatChambre getEtat() {
		return etat;
	}

	public void setEtat(EtatChambre etat) {
		this.etat = etat;
	}


	public Etablissement getEtablissement() {
		return etablissement;
	}

	public void setEtablissement(Etablissement etablissement) {
		this.etablissement = etablissement;
	}

	public List<ImageChambre> getImages() {
		return images;
	}

	public void setImages(List<ImageChambre> images) {
		this.images = images;
	}
    
    
}

