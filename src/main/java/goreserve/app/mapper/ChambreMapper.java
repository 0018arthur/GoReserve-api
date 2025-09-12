package goreserve.app.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import goreserve.app.dto.ChambreRequest;
import goreserve.app.dto.ChambreResponse;
import goreserve.app.entity.Chambre;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.ImageChambre;
import goreserve.app.repository.EtablissementRepository;

@Component
public class ChambreMapper {

    private final EtablissementRepository etablissementRepository;

    public ChambreMapper(EtablissementRepository etablissementRepository) {
        this.etablissementRepository = etablissementRepository;
    }

    public Chambre toEntity(ChambreRequest req) {
        Chambre c = new Chambre();
        c.setTrackingId(UUID.randomUUID());
        c.setNumero(req.getNumero());
        c.setType(req.getType());
        c.setPrixParNuit(req.getPrixParNuit());
        c.setEtat(req.getEtat());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Etablissement non trouvé pour le trackingId fourni."));
            c.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return c;
    }

    public ChambreResponse toResponse(Chambre c) {
        ChambreResponse res = new ChambreResponse();
        res.setTrackingId(c.getTrackingId());
        res.setNumero(c.getNumero());
        res.setType(c.getType());
        res.setPrixParNuit(c.getPrixParNuit());
        res.setEtat(c.getEtat());

        if (c.getEtablissement() != null) {
            res.setNomEtablissement(c.getEtablissement().getNom());
            res.setLocalisationEtablissement(c.getEtablissement().getLocalisation());
        }

        if (c.getImages() != null && !c.getImages().isEmpty()) {
            List<String> imageUrls = c.getImages().stream()
                    .map(ImageChambre::getUrl)
                    .collect(Collectors.toList());
            res.setImages(imageUrls);
        } else {
            res.setImages(List.of());
        }

        return res;
    }
}

