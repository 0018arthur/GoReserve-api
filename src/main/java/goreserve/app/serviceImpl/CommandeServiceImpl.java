package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.CommandeRequest;
import goreserve.app.dto.CommandeResponse;
import goreserve.app.entity.Commande;
import goreserve.app.entity.Menu;
import goreserve.app.mapper.CommandeMapper;
import goreserve.app.repository.CommandeRepository;
import goreserve.app.repository.MenuRepository;
import goreserve.app.service.CommandeService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class CommandeServiceImpl implements CommandeService {

    private final CommandeMapper commandeMapper;
    private final CommandeRepository commandeRepository;
    private final MenuRepository menuRepository;

    public CommandeServiceImpl(
            CommandeMapper commandeMapper,
            CommandeRepository commandeRepository,
            MenuRepository menuRepository) {
        this.commandeMapper = commandeMapper;
        this.commandeRepository = commandeRepository;
        this.menuRepository = menuRepository;
    }

    @Override
    public CommandeResponse createCommande(CommandeRequest request) {
        List<Menu> menus = menuRepository.findAllById(request.getMenuIds());

        if (menus.isEmpty()) {
            throw new RuntimeException("Aucun menu valide trouvé pour les IDs fournis.");
        }

        Commande commande = commandeMapper.toEntity(request, menus);
        Commande saved = commandeRepository.save(commande);
        return commandeMapper.toResponse(saved);
    }

    @Override
    public CommandeResponse updateCommande(CommandeRequest request, UUID trackingId) {
        Commande commande = commandeRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La commande n'existe pas."));

        commande.setStatut(request.getStatut());

        List<Menu> menus = menuRepository.findAllById(request.getMenuIds());
        if (menus.isEmpty()) {
            throw new RuntimeException("Menus introuvables pour les IDs fournis.");
        }

        commande.setMenus(menus);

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
