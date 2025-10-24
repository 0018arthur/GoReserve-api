package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.EquipementHotelRequest;
import goreserve.app.dto.EquipementHotelResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.EquipementHotel;
import goreserve.app.repository.EtablissementRepository;

@Component
public class EquipementHotelMapper {

    private final EtablissementRepository etablissementRepository;

    public EquipementHotelMapper(EtablissementRepository etablissementRepository) {
        this.etablissementRepository = etablissementRepository;
    }

    // --- Convertir Request en Entity ---
    public EquipementHotel toEntity(EquipementHotelRequest req) {
        EquipementHotel e = new EquipementHotel();
        e.setTrackingId(UUID.randomUUID());
        e.setNom(req.getNom());
        e.setCategorie(req.getCategorie());
        e.setDescription(req.getDescription());
        e.setQuantite(req.getQuantite());
        e.setStatut(req.getStatut());
        e.setLocalisation(req.getLocalisation());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement non trouvé pour le trackingId fourni."));
            e.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return e;
    }

    // --- Convertir Entity en Response ---
    public EquipementHotelResponse toResponse(EquipementHotel e) {
        EquipementHotelResponse res = new EquipementHotelResponse();
        res.setTrackingId(e.getTrackingId());
        res.setNom(e.getNom());
        res.setCategorie(e.getCategorie());
        res.setDescription(e.getDescription());
        res.setQuantite(e.getQuantite());
        res.setStatut(e.getStatut());
        res.setLocalisation(e.getLocalisation());

        if (e.getEtablissement() != null) {
            res.setEtablissementTrackingId(e.getEtablissement().getTrackingId());
            res.setNomEtablissement(e.getEtablissement().getNom());
            res.setLocalisationEtablissement(e.getEtablissement().getLocalisation());
        }

        return res;
    }
}
