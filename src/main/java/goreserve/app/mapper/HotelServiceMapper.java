package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.HotelServiceRequest;
import goreserve.app.dto.HotelServiceResponse;
import goreserve.app.entity.HotelService;
import goreserve.app.entity.Etablissement;
import goreserve.app.repository.EtablissementRepository;

@Component
public class HotelServiceMapper {

    private final EtablissementRepository etablissementRepository;

    public HotelServiceMapper(EtablissementRepository etablissementRepository) {
        this.etablissementRepository = etablissementRepository;
    }

    // --- Convertir Request en Entity ---
    public HotelService toEntity(HotelServiceRequest req) {
        HotelService hs = new HotelService();
        hs.setTrackingId(UUID.randomUUID());
        hs.setNom(req.getNom());
        hs.setCategorie(req.getCategorie());
        hs.setDescription(req.getDescription());
        hs.setTypePrix(req.getTypePrix());
        hs.setPrix(req.getPrix());
        hs.setDuree(req.getDuree());
        hs.setDisponibilite(req.getDisponibilite());
        hs.setStatut(req.getStatut());
        hs.setReservationRequise(req.isReservationRequise());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement non trouvé pour le trackingId fourni."));
            hs.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return hs;
    }

    // --- Convertir Entity en Response ---
    public HotelServiceResponse toResponse(HotelService hs) {
        HotelServiceResponse res = new HotelServiceResponse();
        res.setTrackingId(hs.getTrackingId());
        res.setNom(hs.getNom());
        res.setCategorie(hs.getCategorie());
        res.setDescription(hs.getDescription());
        res.setTypePrix(hs.getTypePrix());
        res.setPrix(hs.getPrix());
        res.setDuree(hs.getDuree());
        res.setDisponibilite(hs.getDisponibilite());
        res.setStatut(hs.getStatut());
        res.setReservationRequise(hs.isReservationRequise());

        if (hs.getEtablissement() != null) {
            res.setEtablissementTrackingId(hs.getEtablissement().getTrackingId());
            res.setNomEtablissement(hs.getEtablissement().getNom());
            res.setLocalisationEtablissement(hs.getEtablissement().getLocalisation());
        }

        return res;
    }
}
