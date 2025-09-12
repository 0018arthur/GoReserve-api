package goreserve.app.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import goreserve.app.dto.CommandeRequest;
import goreserve.app.dto.CommandeResponse;
import goreserve.app.entity.Commande;
import goreserve.app.entity.Menu;
import goreserve.app.entity.Utilisateur;
import goreserve.app.repository.UtilisateurRepository;

import java.time.LocalDateTime;

@Component
public class CommandeMapper {

    private final UtilisateurRepository utilisateurRepository;

    public CommandeMapper(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    public Commande toEntity(CommandeRequest req, List<Menu> menus) {
        Commande c = new Commande();
        c.setTrackingId(UUID.randomUUID());
        c.setDateCommande(LocalDateTime.now());
        c.setStatut(req.getStatut());
        c.setMenus(menus);

        if (req.getUtilisateurTrackingId() != null) {
            Utilisateur utilisateur = utilisateurRepository.findByTrackingId(req.getUtilisateurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour le trackingId fourni."));
            c.setClient(utilisateur);
        } else {
            throw new RuntimeException("Le trackingId de l'utilisateur est requis.");
        }

        return c;
    }

    public CommandeResponse toResponse(Commande c) {
        CommandeResponse res = new CommandeResponse();
        res.setTrackingId(c.getTrackingId());
        res.setDateCommande(c.getDateCommande());
        res.setStatut(c.getStatut());

        res.setNomUtilisateur(c.getClient().getNom());
        res.setPrenomUtilisateur(c.getClient().getPrenom());

        if (c.getMenus() != null && !c.getMenus().isEmpty()) {
            List<String> menus = c.getMenus().stream()
                    .map(Menu::getNom) 
                    .collect(Collectors.toList());
            res.setMenus(menus);
        } else {
            res.setMenus(List.of());
        }

        return res;
    }
}

