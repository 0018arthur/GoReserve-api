package goreserve.app.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import goreserve.app.enums.TypeEtablissement;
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
public class Etablissement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID trackingId;

    private String nom;
    
    @Enumerated(EnumType.STRING) 
    @Column(nullable = false)
    private TypeEtablissement type;
    
    private String categorie;
    private String localisation;
    private String contact;
    
    @ManyToOne
	@JoinColumn(name="utilisateurId")
    private Utilisateur gerant;
    
    @JsonManagedReference
    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL)
    private List<ImageEtablissement> imagesEtablissement = new ArrayList<>();
    
    
    @Column(nullable=false)
	@JsonManagedReference
	@OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL)
	private List<DocumentLicenceExploitation> imagesLicenceExploitation = new ArrayList<>();
    
    @Column(nullable=true)
    private boolean reservationTable = false;
    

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
	

	public TypeEtablissement getType() {
		return type;
	}

	public void setType(TypeEtablissement type) {
		this.type = type;
	}

	public String getCategorie() {
		return categorie;
	}

	public void setCategorie(String categorie) {
		this.categorie = categorie;
	}

	public String getLocalisation() {
		return localisation;
	}

	public void setLocalisation(String localisation) {
		this.localisation = localisation;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}


	public Utilisateur getGerant() {
		return gerant;
	}

	public void setGerant(Utilisateur gerant) {
		this.gerant = gerant;
	}

	public List<DocumentLicenceExploitation> getImagesLicenceExploitation() {
		return imagesLicenceExploitation;
	}

	public void setImagesLicenceExploitation(List<DocumentLicenceExploitation> imagesLicenceExploitation) {
		this.imagesLicenceExploitation = imagesLicenceExploitation;
	}

	public List<ImageEtablissement> getImagesEtablissement() {
		return imagesEtablissement;
	}

	public void setImagesEtablissement(List<ImageEtablissement> imagesEtablissement) {
		this.imagesEtablissement = imagesEtablissement;
	}

	public boolean isReservationTable() {
		return reservationTable;
	}

	public void setReservationTable(boolean reservationTable) {
		this.reservationTable = reservationTable;
	}

    
}


