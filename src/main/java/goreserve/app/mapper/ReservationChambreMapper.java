package goreserve.app.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import goreserve.app.dto.ReservationChambreRequest;
import goreserve.app.dto.ReservationChambreResponse;
import goreserve.app.entity.Chambre;
import goreserve.app.entity.ReservationChambre;
import goreserve.app.entity.TableRestaurant;
import goreserve.app.entity.Utilisateur;
import goreserve.app.repository.ChambreRepository;
import goreserve.app.repository.UtilisateurRepository;

@Component
public class ReservationChambreMapper {

    private final UtilisateurRepository utilisateurRepository;
    private final ChambreRepository chambreRepository;

    public ReservationChambreMapper(UtilisateurRepository utilisateurRepository, ChambreRepository chambreRepository) {
        this.utilisateurRepository = utilisateurRepository;
        this.chambreRepository = chambreRepository;
    }

    public ReservationChambre toEntity(ReservationChambreRequest req) {
        ReservationChambre r = new ReservationChambre();
        r.setTrackingId(UUID.randomUUID());
        r.setDateDebut(req.getDateDebut());
        r.setDateFin(req.getDateFin());
        r.setStatut(req.getStatut());

        // Récupérer l'utilisateur via le trackingId
        if (req.getClientTrackingId() != null) {
            Utilisateur utilisateur = utilisateurRepository.findByTrackingId(req.getClientTrackingId())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour l'identifiant fourni."));
            r.setClient(utilisateur);
        } else {
            throw new RuntimeException("Le trackingId de l'utilisateur est requis.");
        }
        
     // Récupérer les chambres
        if (req.getChambreTrackingIds() != null && !req.getChambreTrackingIds().isEmpty()) {
            List<Chambre> chambres = req.getChambreTrackingIds().stream()
                    .map(id -> chambreRepository.findByTrackingId(id)
                            .orElseThrow(() -> new RuntimeException("Chambre non trouvée pour l'identifiant : " + id)))
                    .collect(Collectors.toList());

            	r.setChambres(chambres);
        } else {
            throw new RuntimeException("Au moins un trackingId de chambre est requis.");
        }

        return r;
    }

    public ReservationChambreResponse toResponse(ReservationChambre r) {
        ReservationChambreResponse res = new ReservationChambreResponse();
        res.setTrackingId(r.getTrackingId());
        res.setDateDebut(r.getDateDebut());
        res.setDateFin(r.getDateFin());
        res.setStatut(r.getStatut());
        res.setNomUtilisateur(r.getClient().getNom());
        res.setPrenomUtilisateur(r.getClient().getPrenom());
        if (r.getChambres() != null && !r.getChambres().isEmpty()) {
            res.setChambres(r.getChambres());
        }

        return res;
    }
}
