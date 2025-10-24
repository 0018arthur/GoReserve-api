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
        c.setPrixReservation(req.getPrixReservation());
        c.setCapacite(req.getCapacite());
        c.setDescription(req.getDescription());
        c.setSurface(req.getSurface());
        c.setEtage(req.getEtage());
        c.setVue(req.getVue());
        c.setWifi(req.isWifi());
        c.setEtat(req.getEtat());
        c.setStatut(req.getStatut());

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
        res.setPrixReservation(c.getPrixReservation());
        res.setCapacite(c.getCapacite());
        res.setDescription(c.getDescription());
        res.setSurface(c.getSurface());
        res.setEtage(c.getEtage());
        res.setVue(c.getVue());
        res.setWifi(c.isWifi());
        res.setEtat(c.getEtat());
        res.setStatut(c.getStatut());
        res.setReservations(c.getReservations());

        if (c.getEtablissement() != null) {
        	res.setEtablissementTrackingId(c.getEtablissement().getTrackingId());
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
