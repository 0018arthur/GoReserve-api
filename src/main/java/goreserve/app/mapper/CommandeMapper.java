package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.CommandeRequest;
import goreserve.app.dto.CommandeResponse;
import goreserve.app.entity.Commande;
import goreserve.app.entity.Livreur;
import goreserve.app.entity.Panier;
import goreserve.app.entity.Utilisateur;
import goreserve.app.repository.PanierRepository;
import goreserve.app.repository.UtilisateurRepository;
import goreserve.app.repository.LivreurRepository;
import java.time.LocalDateTime;

@Component
public class CommandeMapper {

    private final UtilisateurRepository utilisateurRepository;
    private final PanierRepository panierRepository;
    private final LivreurRepository LivreurRepository;

    public CommandeMapper(UtilisateurRepository utilisateurRepository, PanierRepository panierRepository, LivreurRepository LivreurRepository) {
        this.utilisateurRepository = utilisateurRepository;
        this.panierRepository = panierRepository;
        this.LivreurRepository = LivreurRepository;
    }

    public Commande toEntity(CommandeRequest req) {
        Commande c = new Commande();
        c.setTrackingId(UUID.randomUUID());
        c.setDateHeureCommande(LocalDateTime.now());
        c.setStatut(req.getStatut());
        c.setAdresseLivraison(req.getAdresseLivraison());
        c.setModePaiement(req.getModePaiement());
        c.setPrixTotal(req.getPrixTotal());
        if (req.getUtilisateurTrackingId() != null) {
            Utilisateur utilisateur = utilisateurRepository.findByTrackingId(req.getUtilisateurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour le trackingId fourni."));
            c.setClient(utilisateur);
        } else {
            throw new RuntimeException("Le trackingId de l'utilisateur est requis.");
        }
        
        if (req.getPanierTrackingId() != null) {
            Panier panier = panierRepository.findByTrackingId(req.getPanierTrackingId())
                    .orElseThrow(() -> new RuntimeException("Panier non trouvé pour le trackingId fourni."));
            c.setPanier(panier);
        } else {
            throw new RuntimeException("Le trackingId du panier est requis.");
        }
        
        // Le livreur est optionnel lors de la création de la commande
        // Il sera assigné plus tard par le gérant
        if (req.getLivreurTrackingId() != null) {
            Livreur livreur = LivreurRepository.findByTrackingId(req.getLivreurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Livreur non trouvé pour le trackingId fourni."));
            c.setLivreur(livreur);
        }
        // Sinon, le livreur reste null (sera assigné ultérieurement)

        return c;
    }

    public CommandeResponse toResponse(Commande c) {
        CommandeResponse res = new CommandeResponse();
        res.setTrackingId(c.getTrackingId());
        res.setDateHeureCommande(c.getDateHeureCommande());
        res.setStatut(c.getStatut());
        res.setAdresseLivraison(c.getAdresseLivraison());
        res.setModePaiement(c.getModePaiement());
        res.setNomUtilisateur(c.getClient().getNom());
        res.setPrenomUtilisateur(c.getClient().getPrenom());
        res.setUtilisateurTrackingId(c.getClient().getTrackingId());
        res.setPrixTotal(c.getPrixTotal());
        res.setPanierTrackingId(c.getPanier().getTrackingId());
        if (c.getLivreur() != null) {
			res.setTelephoneLivreur(c.getLivreur().getUtilisateur().getTelephone());
			res.setNomLivreur(c.getLivreur().getUtilisateur().getNom());
			res.setPrenomLivreur(c.getLivreur().getUtilisateur().getPrenom());
			res.setLivreurTrackingId(c.getLivreur().getTrackingId());
		}
        
        return res;
    }
}

