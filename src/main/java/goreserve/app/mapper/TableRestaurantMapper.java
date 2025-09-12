package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.TableRestaurantRequest;
import goreserve.app.dto.TableRestaurantResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.TableRestaurant;
import goreserve.app.repository.EtablissementRepository;

@Component
public class TableRestaurantMapper {

    private final EtablissementRepository etablissementRepository;

    public TableRestaurantMapper(EtablissementRepository etablissementRepository) {
        this.etablissementRepository = etablissementRepository;
    }

    public TableRestaurant toEntity(TableRestaurantRequest req) {
        TableRestaurant t = new TableRestaurant();
        t.setTrackingId(UUID.randomUUID());
        t.setNumero(req.getNumero());
        t.setCapacite(req.getCapacite());
        t.setEtat(req.getEtat());

        if (req.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(req.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Etablissement non trouvé pour le trackingId fourni."));
            t.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId de l'établissement est requis.");
        }

        return t;
    }

    public TableRestaurantResponse toResponse(TableRestaurant t) {
        TableRestaurantResponse res = new TableRestaurantResponse();
        res.setTrackingId(t.getTrackingId());
        res.setNumero(t.getNumero());
        res.setCapacite(t.getCapacite());
        res.setEtat(t.getEtat());

        if (t.getEtablissement() != null) {
            res.setNomEtablissement(t.getEtablissement().getNom());
            res.setLocalisationEtablissement(t.getEtablissement().getLocalisation());
        }

        return res;
    }
}
