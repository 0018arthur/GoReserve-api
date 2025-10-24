package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.LivreurRequest;
import goreserve.app.dto.LivreurResponse;
import goreserve.app.entity.Livreur;
import goreserve.app.entity.Utilisateur;
import goreserve.app.repository.UtilisateurRepository;

@Component
public class LivreurMapper {

    private final UtilisateurRepository utilisateurRepository;

    public LivreurMapper(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }


    public Livreur toEntity(LivreurRequest req) {
        Livreur livreur = new Livreur();
        livreur.setTrackingId(UUID.randomUUID());
        livreur.setMoyenTransport(req.getMoyenTransport());
        livreur.setMatriculeVehicule(req.getMatriculeVehicule());
        livreur.setDisponibilite(req.isDisponibilite());

        if (req.getUtilisateurTrackingId() != null) {
            Utilisateur utilisateur = utilisateurRepository.findByTrackingId(req.getUtilisateurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour le trackingId fourni."));
            livreur.setUtilisateur(utilisateur);
        } else {
            throw new RuntimeException("Le trackingId de l'utilisateur est requis.");
        }

        return livreur;
    }


    public LivreurResponse toResponse(Livreur livreur) {
        LivreurResponse res = new LivreurResponse();
        res.setTrackingId(livreur.getTrackingId());
        res.setMoyenTransport(livreur.getMoyenTransport());
        res.setMatriculeVehicule(livreur.getMatriculeVehicule());
        res.setDisponibilite(livreur.isDisponibilite());

        if (livreur.getUtilisateur() != null) {
            res.setNomUtilisateur(livreur.getUtilisateur().getNom());
            res.setPrenomUtilisateur(livreur.getUtilisateur().getPrenom());
            res.setUtilisateurTrackingId(livreur.getUtilisateur().getTrackingId());
        }

        return res;
    }
}
