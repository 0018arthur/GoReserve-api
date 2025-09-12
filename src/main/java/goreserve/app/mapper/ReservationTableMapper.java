package goreserve.app.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import goreserve.app.dto.ReservationTableRequest;
import goreserve.app.dto.ReservationTableResponse;
import goreserve.app.entity.Utilisateur;
import goreserve.app.entity.ReservationTable;
import goreserve.app.entity.TableRestaurant;
import goreserve.app.repository.UtilisateurRepository;
import goreserve.app.repository.TableRestaurantRepository;

@Component
public class ReservationTableMapper {

    private final UtilisateurRepository utilisateurRepository;
    private final TableRestaurantRepository tableRestaurantRepository;

    public ReservationTableMapper(UtilisateurRepository utilisateurRepository,
                                  TableRestaurantRepository tableRestaurantRepository) {
        this.utilisateurRepository = utilisateurRepository;
        this.tableRestaurantRepository = tableRestaurantRepository;
    }

    public ReservationTable toEntity(ReservationTableRequest req) {
        ReservationTable reservation = new ReservationTable();
        reservation.setTrackingId(UUID.randomUUID());
        reservation.setDate(req.getDate());
        reservation.setHeure(req.getHeure());
        reservation.setStatut(req.getStatut());
        reservation.setNombreDePersonnes(req.getNombreDePersonnes());

        // Récupérer l'utilisateur (client)
        if (req.getClientTrackingId() != null) {
            Utilisateur client = utilisateurRepository.findByTrackingId(req.getClientTrackingId())
                    .orElseThrow(() -> new RuntimeException("Client non trouvé pour l'identifiant fourni."));
            reservation.setClient(client);
        } else {
            throw new RuntimeException("Le trackingId du client est requis.");
        }

        // Récupérer les tables
        if (req.getTableTrackingIds() != null && !req.getTableTrackingIds().isEmpty()) {
            List<TableRestaurant> tables = req.getTableTrackingIds().stream()
                    .map(id -> tableRestaurantRepository.findByTrackingId(id)
                            .orElseThrow(() -> new RuntimeException("Table non trouvée pour l'identifiant : " + id)))
                    .collect(Collectors.toList());

            reservation.setTablesRestaurant(tables);
        } else {
            throw new RuntimeException("Au moins un trackingId de table est requis.");
        }

        return reservation;
    }

    public ReservationTableResponse toResponse(ReservationTable r) {
        ReservationTableResponse res = new ReservationTableResponse();
        res.setTrackingId(r.getTrackingId());
        res.setDate(r.getDate());
        res.setHeure(r.getHeure());
        res.setStatut(r.getStatut());
        res.setNombreDePersonnes(r.getNombreDePersonnes());

        if (r.getClient() != null) {
            res.setNomClient(r.getClient().getNom());
            res.setPrenomClient(r.getClient().getPrenom());
        }

        if (r.getTablesRestaurant() != null && !r.getTablesRestaurant().isEmpty()) {
            res.setTablesRestaurant(r.getTablesRestaurant());
        }


        return res;
    }
}
