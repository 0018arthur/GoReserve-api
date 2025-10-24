package goreserve.app.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;


import goreserve.app.enums.StatutReservationTable;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;


@Entity
public class ReservationTable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID trackingId;
		    
    private LocalDate dateReservation;
    private String heureReservation;
    private int nombrePersonnes;
    
    private String nomClient;
    private String email;
    private String telephone;
    
    @Enumerated(EnumType.STRING)
    private StatutReservationTable statut = StatutReservationTable.EN_ATTENTE;

    @ManyToOne
    private Utilisateur client;
    
    @ManyToOne
    private Etablissement etablissement;
    
    @OneToOne(mappedBy = "reservationTable", cascade = CascadeType.ALL)
    private FactureReservationTable facture;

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

	public LocalDate getDateReservation() {
		return dateReservation;
	}

	public void setDateReservation(LocalDate dateReservation) {
		this.dateReservation = dateReservation;
	}

	public String getHeureReservation() {
		return heureReservation;
	}

	public void setHeureReservation(String heureReservation) {
		this.heureReservation = heureReservation;
	}

	public int getNombrePersonnes() {
		return nombrePersonnes;
	}

	public void setNombrePersonnes(int nombrePersonnes) {
		this.nombrePersonnes = nombrePersonnes;
	}

	public String getNomClient() {
		return nomClient;
	}

	public void setNomClient(String nomClient) {
		this.nomClient = nomClient;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelephone() {
		return telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	public StatutReservationTable getStatut() {
		return statut;
	}

	public void setStatut(StatutReservationTable statut) {
		this.statut = statut;
	}

	public Utilisateur getClient() {
		return client;
	}

	public void setClient(Utilisateur client) {
		this.client = client;
	}

	public Etablissement getEtablissement() {
		return etablissement;
	}

	public void setEtablissement(Etablissement etablissement) {
		this.etablissement = etablissement;
	}

	public FactureReservationTable getFacture() {
		return facture;
	}

	public void setFacture(FactureReservationTable facture) {
		this.facture = facture;
	}
	
    
}

