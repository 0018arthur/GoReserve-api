package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.CommandeRequest;
import goreserve.app.dto.CommandeResponse;
import goreserve.app.entity.Commande;
import goreserve.app.entity.Livreur;
import goreserve.app.entity.Panier;
import goreserve.app.entity.Utilisateur;
import goreserve.app.mapper.CommandeMapper;
import goreserve.app.repository.CommandeRepository;
import goreserve.app.repository.MenuRepository;
import goreserve.app.repository.PanierRepository;
import goreserve.app.repository.UtilisateurRepository;
import goreserve.app.repository.LivreurRepository;
import goreserve.app.service.CommandeService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class CommandeServiceImpl implements CommandeService {

    private final CommandeMapper commandeMapper;
    private final CommandeRepository commandeRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PanierRepository panierRepository;
    private final LivreurRepository LivreurRepository;

    public CommandeServiceImpl(
            CommandeMapper commandeMapper,
            CommandeRepository commandeRepository,
            MenuRepository menuRepository,
			UtilisateurRepository utilisateurRepository,
			PanierRepository panierRepository,
			LivreurRepository LivreurRepository) {
        this.commandeMapper = commandeMapper;
        this.commandeRepository = commandeRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.panierRepository = panierRepository;
        this.LivreurRepository = LivreurRepository;
    }

    @Override
    public CommandeResponse createCommande(CommandeRequest request) {
        Commande commande = commandeMapper.toEntity(request);
        Commande saved = commandeRepository.save(commande);
        return commandeMapper.toResponse(saved);
    }

    @Override
    public CommandeResponse updateCommande(UUID trackingId, CommandeRequest request) {
        Commande commande = commandeRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La commande n'existe pas."));

        commande.setStatut(request.getStatut());
        commande.setModePaiement(request.getModePaiement());
        commande.setAdresseLivraison(request.getAdresseLivraison());
        commande.setPrixTotal(request.getPrixTotal());
        commande.setDateHeureCommande(commande.getDateHeureCommande());
        if (request.getUtilisateurTrackingId() != null) {
            Utilisateur utilisateur = utilisateurRepository.findByTrackingId(request.getUtilisateurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour le trackingId fourni."));
            commande.setClient(utilisateur);
        } else {
            throw new RuntimeException("Le trackingId de l'utilisateur est requis.");
        }
        
        if (request.getPanierTrackingId() != null) {
            Panier panier = panierRepository.findByTrackingId(request.getPanierTrackingId())
                    .orElseThrow(() -> new RuntimeException("Panier non trouvé pour le trackingId fourni."));
            commande.setPanier(panier);
        } else {
            throw new RuntimeException("Le trackingId du panier est requis.");
        }
        // Le livreur est optionnel lors de la mise à jour du statut
        // Il n'est requis que lors de l'assignement explicite d'un livreur
        if (request.getLivreurTrackingId() != null) {
            Livreur livreur = LivreurRepository.findByTrackingId(request.getLivreurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Livreur non trouvé pour le trackingId fourni."));
            commande.setLivreur(livreur);
        }
        // Sinon, on garde le livreur existant (ou null si pas encore assigné)

        Commande updated = commandeRepository.save(commande);
        return commandeMapper.toResponse(updated);
    }

    @Override
    public void deleteCommande(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Commande commande = commandeRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La commande n'existe pas."));

        commandeRepository.delete(commande);
    }

    @Override
    public List<CommandeResponse> listeCommande() {
        return commandeRepository.findAll()
                .stream()
                .map(commandeMapper::toResponse)
                .toList();
    }

    @Override
    public CommandeResponse getCommande(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Commande commande = commandeRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La commande n'existe pas."));

        return commandeMapper.toResponse(commande);
    }
}
