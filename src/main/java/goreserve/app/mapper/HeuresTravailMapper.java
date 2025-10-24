package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.HeuresTravailRequest;
import goreserve.app.dto.HeuresTravailResponse;
import goreserve.app.entity.HeuresTravail;
import goreserve.app.entity.Etablissement;
import goreserve.app.repository.EtablissementRepository;

@Component
public class HeuresTravailMapper {

    private final EtablissementRepository etablissementRepository;

    public HeuresTravailMapper(EtablissementRepository etablissementRepository) {
        this.etablissementRepository = etablissementRepository;
    }

    public HeuresTravail toEntity(HeuresTravailRequest req) {
        HeuresTravail h = new HeuresTravail();
        h.setTrackingId(UUID.randomUUID());
        h.setJourSemaine(req.getJourSemaine());
        h.setHeureOuverture(req.getHeureOuverture());
        h.setHeureFermeture(req.getHeureFermeture());
        h.setEstFerme(req.isEstFerme());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Etablissement non trouvé pour le trackingId fourni."));
            h.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return h;
    }

    public HeuresTravailResponse toResponse(HeuresTravail h) {
        HeuresTravailResponse res = new HeuresTravailResponse();
        res.setTrackingId(h.getTrackingId());
        res.setJourSemaine(h.getJourSemaine());
        res.setHeureOuverture(h.getHeureOuverture());
        res.setHeureFermeture(h.getHeureFermeture());
        res.setEstFerme(h.isEstFerme());

        if (h.getEtablissement() != null) {
            res.setEtablissementTrackingId(h.getEtablissement().getTrackingId());
            res.setNomEtablissement(h.getEtablissement().getNom());
            res.setLocalisationEtablissement(h.getEtablissement().getLocalisation());
        }

        return res;
    }
}
