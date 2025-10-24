package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.RestaurantServiceRequest;
import goreserve.app.dto.RestaurantServiceResponse;
import goreserve.app.entity.RestaurantService;
import goreserve.app.entity.Etablissement;
import goreserve.app.repository.EtablissementRepository;

@Component
public class RestaurantServiceMapper {

    private final EtablissementRepository etablissementRepository;

    public RestaurantServiceMapper(EtablissementRepository etablissementRepository) {
        this.etablissementRepository = etablissementRepository;
    }

    // --- Convertir Request en Entity ---
    public RestaurantService toEntity(RestaurantServiceRequest req) {
        RestaurantService rs = new RestaurantService();
        rs.setTrackingId(UUID.randomUUID());
        rs.setNom(req.getNom());
        rs.setDescription(req.getDescription());
        rs.setTypePrix(req.getTypePrix());
        rs.setDisponibilite(req.getDisponibilite());
        rs.setStatut(req.getStatut());
        rs.setReservationRequise(req.isReservationRequise());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement non trouvé pour le trackingId fourni."));
            rs.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return rs;
    }

    // --- Convertir Entity en Response ---
    public RestaurantServiceResponse toResponse(RestaurantService rs) {
        RestaurantServiceResponse res = new RestaurantServiceResponse();
        res.setTrackingId(rs.getTrackingId());
        res.setNom(rs.getNom());
        res.setDescription(rs.getDescription());
        res.setTypePrix(rs.getTypePrix());
        res.setDisponibilite(rs.getDisponibilite());
        res.setStatut(rs.getStatut());
        res.setReservationRequise(rs.isReservationRequise());

        if (rs.getEtablissement() != null) {
            res.setEtablissementTrackingId(rs.getEtablissement().getTrackingId());
            res.setNomEtablissement(rs.getEtablissement().getNom());
            res.setLocalisationEtablissement(rs.getEtablissement().getLocalisation());
        }

        return res;
    }
}
