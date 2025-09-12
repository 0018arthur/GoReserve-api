package goreserve.app.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;


import goreserve.app.enums.StatutReservationTable;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;


@Entity
public class ReservationTable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID trackingId;
		    
    private LocalDate date;
    private LocalTime heure;
    private int nombreDePersonnes;
    
    @Enumerated(EnumType.STRING)
    private StatutReservationTable statut = StatutReservationTable.EN_ATTENTE;

    @ManyToOne
    private Utilisateur client;

    @ManyToMany
    @JoinTable(
        name = "reservation_table_table",
        joinColumns = @JoinColumn(name = "reservation_id"),
        inverseJoinColumns = @JoinColumn(name = "table_id")
    )
    private List<TableRestaurant> tablesRestaurant;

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

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getHeure() {
		return heure;
	}

	public void setHeure(LocalTime heure) {
		this.heure = heure;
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

	public List<TableRestaurant> getTablesRestaurant() {
		return tablesRestaurant;
	}

	public void setTablesRestaurant(List<TableRestaurant> tablesRestaurant) {
		tablesRestaurant = tablesRestaurant;
	}

	public int getNombreDePersonnes() {
		return nombreDePersonnes;
	}

	public void setNombreDePersonnes(int nombreDePersonnes) {
		this.nombreDePersonnes = nombreDePersonnes;
	}
    
	
    
}

