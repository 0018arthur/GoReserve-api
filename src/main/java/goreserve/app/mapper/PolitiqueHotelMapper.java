package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.PolitiqueHotelRequest;
import goreserve.app.dto.PolitiqueHotelResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.PolitiqueHotel;
import goreserve.app.repository.EtablissementRepository;

@Component
public class PolitiqueHotelMapper {

    private final EtablissementRepository etablissementRepository;

    public PolitiqueHotelMapper(EtablissementRepository etablissementRepository) {
        this.etablissementRepository = etablissementRepository;
    }

    // --- Convertir Request en Entity ---
    public PolitiqueHotel toEntity(PolitiqueHotelRequest req) {
        PolitiqueHotel p = new PolitiqueHotel();
        p.setTrackingId(UUID.randomUUID());
        p.setTitre(req.getTitre());
        p.setCategorie(req.getCategorie());
        p.setDescription(req.getDescription());
        p.setContenu(req.getContenu());
        p.setPriorite(req.getPriorite());
        p.setApplicableA(req.getApplicableA());
        p.setDateEffet(req.getDateEffet());
        p.setDateExpiration(req.getDateExpiration());
        p.setStatut(req.getStatut());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement non trouvé pour le trackingId fourni."));
            p.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return p;
    }

    // --- Convertir Entity en Response ---
    public PolitiqueHotelResponse toResponse(PolitiqueHotel p) {
        PolitiqueHotelResponse res = new PolitiqueHotelResponse();
        res.setTrackingId(p.getTrackingId());
        res.setTitre(p.getTitre());
        res.setCategorie(p.getCategorie());
        res.setDescription(p.getDescription());
        res.setContenu(p.getContenu());
        res.setPriorite(p.getPriorite());
        res.setApplicableA(p.getApplicableA());
        res.setDateEffet(p.getDateEffet());
        res.setDateExpiration(p.getDateExpiration());
        res.setStatut(p.getStatut());

        if (p.getEtablissement() != null) {
            res.setEtablissementTrackingId(p.getEtablissement().getTrackingId());
            res.setNomEtablissement(p.getEtablissement().getNom());
            res.setLocalisationEtablissement(p.getEtablissement().getLocalisation());
        }

        return res;
    }
}
