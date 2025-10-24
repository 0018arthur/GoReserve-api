package goreserve.app.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import goreserve.app.dto.MenuRequest;
import goreserve.app.dto.MenuResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.ImageMenu;
import goreserve.app.entity.Menu;
import goreserve.app.repository.EtablissementRepository;

@Component
public class MenuMapper {

    private final EtablissementRepository etablissementRepository;

    public MenuMapper(EtablissementRepository etablissementRepository) {
        this.etablissementRepository = etablissementRepository;
    }

    public Menu toEntity(MenuRequest req) {
        Menu m = new Menu();
        m.setTrackingId(UUID.randomUUID());
        m.setNom(req.getNom());
        m.setDescription(req.getDescription());
        m.setPrix(req.getPrix());
        m.setCategorie(req.getCategorie());
        m.setTempsPreparation(req.getTempsPreparation());
        m.setEtat(req.getEtat());
        m.setStatut(req.getStatut());
        m.setSpecial(req.isSpecial());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                .orElseThrow(() -> new RuntimeException("Etablissement non trouvé pour le trackingId fourni."));
            m.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return m;
    }

    public MenuResponse toResponse(Menu m) {
        MenuResponse res = new MenuResponse();
        res.setTrackingId(m.getTrackingId());
        res.setNom(m.getNom());
        res.setDescription(m.getDescription());
        res.setPrix(m.getPrix());
        res.setCategorie(m.getCategorie());
        res.setTempsPreparation(m.getTempsPreparation());
        res.setEtat(m.getEtat());
        res.setStatut(m.getStatut());
        res.setSpecial(m.isSpecial());

        if (m.getEtablissement() != null) {
        	res.setEtablissementTrackingId(m.getEtablissement().getTrackingId());
            res.setNomEtablissement(m.getEtablissement().getNom());
            res.setLocalisationEtablissement(m.getEtablissement().getLocalisation());
        }

        if (m.getImages() != null && !m.getImages().isEmpty()) {
            List<String> imageUrls = m.getImages().stream()
                .map(ImageMenu::getUrl)
                .collect(Collectors.toList());
            res.setImages(imageUrls);
        } else {
            res.setImages(List.of());
        }

        return res;
    }
}

