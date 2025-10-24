package goreserve.app.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import goreserve.app.dto.EtablissementRequest;
import goreserve.app.dto.EtablissementResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.ImageEtablissement;
import goreserve.app.entity.ImagePieceIdentite;
import goreserve.app.entity.Utilisateur;
import goreserve.app.entity.DocumentLicenceExploitation;
import goreserve.app.repository.UtilisateurRepository;

@Component
public class EtablissementMapper {

    private final UtilisateurRepository utilisateurRepository;

    public EtablissementMapper(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    public Etablissement toEntity(EtablissementRequest req) {
        Etablissement e = new Etablissement();
        e.setTrackingId(UUID.randomUUID());
        e.setNom(req.getNom());
        e.setType(req.getType());
        e.setCategorie(req.getCategorie());
        e.setLocalisation(req.getLocalisation());
        e.setContact(req.getContact());
        e.setReservationTable(req.isReservationTable());

        if (req.getGerantTrackingId() != null) {
        	Utilisateur utilisateur = utilisateurRepository.findByTrackingId(req.getGerantTrackingId())
                    .orElseThrow(() -> new RuntimeException("Gérant non trouvé pour le trackingId fourni."));
            e.setGerant(utilisateur);
        } else {
            throw new RuntimeException("Le trackingId du gérant est requis.");
        }
        
        return e;
    }

    public EtablissementResponse toResponse(Etablissement e) {
        EtablissementResponse res = new EtablissementResponse();
        res.setTrackingId(e.getTrackingId());
        res.setNom(e.getNom());
        res.setType(e.getType());
        res.setCategorie(e.getCategorie());
        res.setLocalisation(e.getLocalisation());
        res.setContact(e.getContact());
        res.setReservationTable(e.isReservationTable());

        if (e.getGerant() != null) {
            res.setNomGerant(e.getGerant().getNom());
            res.setPrenomGerant(e.getGerant().getPrenom());
            res.setGerantTrackingId(e.getGerant().getTrackingId());
        }


        if (e.getImagesEtablissement() != null && !e.getImagesEtablissement().isEmpty()) {
            List<String> urlsEtab = e.getImagesEtablissement().stream()
                    .map(ImageEtablissement::getUrl)
                    .collect(Collectors.toList());
            res.setImagesEtablissement(urlsEtab);
        } else {
            res.setImagesEtablissement(List.of());
        }


        if (e.getImagesLicenceExploitation() != null && !e.getImagesLicenceExploitation().isEmpty()) {
            List<String> urlsLicence = e.getImagesLicenceExploitation().stream()
                    .map(DocumentLicenceExploitation::getUrl)
                    .collect(Collectors.toList());
            res.setImagesLicenceExploitation(urlsLicence);
        } else {
            res.setImagesLicenceExploitation(List.of());
        }

        return res;
    }
}

