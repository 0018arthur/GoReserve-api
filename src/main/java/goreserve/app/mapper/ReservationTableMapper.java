package goreserve.app.mapper;

import java.util.UUID;


import org.springframework.stereotype.Component;

import goreserve.app.dto.ReservationTableRequest;
import goreserve.app.dto.ReservationTableResponse;
import goreserve.app.entity.Utilisateur;
import goreserve.app.enums.StatutReservationTable;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.ReservationTable;
import goreserve.app.repository.UtilisateurRepository;
import goreserve.app.repository.EtablissementRepository;

@Component
public class ReservationTableMapper {

    private final UtilisateurRepository utilisateurRepository;
    private final EtablissementRepository etablissementRepository;

    public ReservationTableMapper(UtilisateurRepository utilisateurRepository,
    		EtablissementRepository etablissementRepository) {
        this.utilisateurRepository = utilisateurRepository;
        this.etablissementRepository = etablissementRepository;
    }

    public ReservationTable toEntity(ReservationTableRequest req) {
        ReservationTable reservation = new ReservationTable();
        reservation.setTrackingId(UUID.randomUUID());
        reservation.setDateReservation(req.getDateReservation());
        reservation.setHeureReservation(req.getHeureReservation());
        reservation.setStatut(StatutReservationTable.EN_ATTENTE);
        reservation.setNombrePersonnes(req.getNombrePersonnes());
        reservation.setNomClient(req.getNomClient());
        reservation.setEmail(req.getEmail());
        reservation.setTelephone(req.getTelephone());

        // Récupérer l'utilisateur (client)
        if (req.getUtilisateurTrackingId() != null) {
            Utilisateur client = utilisateurRepository.findByTrackingId(req.getUtilisateurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Client non trouvé pour l'identifiant fourni."));
            reservation.setClient(client);
        } else {
            throw new RuntimeException("Le trackingId du client est requis.");
        }
        
        // Récupérer l'etablissement
        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Etablissement non trouvé pour l'identifiant fourni."));
            reservation.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId du l'etablissement est requis.");
        }


        return reservation;
    }

    public ReservationTableResponse toResponse(ReservationTable r) {
        ReservationTableResponse res = new ReservationTableResponse();
        res.setTrackingId(r.getTrackingId());
        res.setDateReservation(r.getDateReservation());
        res.setHeureReservation(r.getHeureReservation());
        res.setStatut(r.getStatut());
        res.setNombrePersonnes(r.getNombrePersonnes());
        res.setNomClient(r.getNomClient());
		res.setEmail(r.getEmail());
		res.setTelephone(r.getTelephone());
		res.setUtilisateurTrackingId(r.getClient().getTrackingId());
		res.setEtablissementTrackingId(r.getEtablissement().getTrackingId());
		res.setEtablissementNom(r.getEtablissement().getNom());

        return res;
    }
}
