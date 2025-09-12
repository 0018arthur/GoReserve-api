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
        Menu menu = new Menu();
        menu.setTrackingId(UUID.randomUUID());
        menu.setNom(req.getNom());
        menu.setDescription(req.getDescription());
        menu.setPrix(req.getPrix());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                .orElseThrow(() -> new RuntimeException("Etablissement non trouvé pour le trackingId fourni."));
            menu.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return menu;
    }

    public MenuResponse toResponse(Menu menu) {
        MenuResponse res = new MenuResponse();
        res.setTrackingId(menu.getTrackingId());
        res.setNom(menu.getNom());
        res.setDescription(menu.getDescription());
        res.setPrix(menu.getPrix());

        if (menu.getEtablissement() != null) {
            res.setNomEtablissement(menu.getEtablissement().getNom());
            res.setLocalisationEtablissement(menu.getEtablissement().getLocalisation());
        }

        if (menu.getImages() != null && !menu.getImages().isEmpty()) {
            List<String> imageUrls = menu.getImages().stream()
                .map(ImageMenu::getUrl)
                .collect(Collectors.toList());
            res.setImages(imageUrls);
        } else {
            res.setImages(List.of());
        }

        return res;
    }
}

