package goreserve.app.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import goreserve.app.enums.EtatChambre;
import goreserve.app.enums.StatutChambre;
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
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private UUID trackingId;

    @Column(nullable = false, unique = true)
    private int numero;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private double prixParNuit;
    
    @Column(nullable = false)
    private double prixReservation;

    @Column(nullable = false)
    private int capacite;

    @Column(nullable = false, length = 1000)
    private String description;
    
    @Column(nullable = false)
    private double surface;

    @Column(nullable = false)
    private int etage;
    
    @Column(nullable = false)
    private String vue;

    @Enumerated(EnumType.STRING)
    private EtatChambre etat = EtatChambre.DISPONIBLE;
    
    @Enumerated(EnumType.STRING)
    private StatutChambre statut = StatutChambre.INACTIF;

    @Column(nullable = false)
    private boolean wifi = false;

    @ManyToOne
    @JoinColumn(name = "etablissement_id")
    private Etablissement etablissement;

    @JsonManagedReference
    @OneToMany(mappedBy = "chambre", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImageChambre> images;
    
    @OneToMany(mappedBy = "chambre", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ReservationChambre> reservations = new ArrayList<>();


    // Getters & Setters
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

    public double getPrixReservation() {
		return prixReservation;
	}

	public void setPrixReservation(double prixReservation) {
		this.prixReservation = prixReservation;
	}

	public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public int getEtage() {
        return etage;
    }

    public void setEtage(int etage) {
        this.etage = etage;
    }

    public String getVue() {
        return vue;
    }

    public void setVue(String vue) {
        this.vue = vue;
    }

    public EtatChambre getEtat() {
        return etat;
    }

    public void setEtat(EtatChambre etat) {
        this.etat = etat;
    }

    public boolean isWifi() {
        return wifi;
    }

    public void setWifi(boolean wifi) {
        this.wifi = wifi;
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

	public StatutChambre getStatut() {
		return statut;
	}

	public void setStatut(StatutChambre statut) {
		this.statut = statut;
	}

	public List<ReservationChambre> getReservations() {
		return reservations;
	}

	public void setReservations(List<ReservationChambre> reservations) {
		this.reservations = reservations;
	}
    
	
    
}
