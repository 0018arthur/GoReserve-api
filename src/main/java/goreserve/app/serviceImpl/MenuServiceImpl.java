package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.MenuRequest;
import goreserve.app.dto.MenuResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.Menu;
import goreserve.app.mapper.MenuMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.MenuRepository;
import goreserve.app.service.MenuService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class MenuServiceImpl implements MenuService {

    private final MenuMapper menuMapper;
    private final MenuRepository menuRepository;
    private final EtablissementRepository etablissementRepository;

    public MenuServiceImpl(
            MenuMapper menuMapper,
            MenuRepository menuRepository,
            EtablissementRepository etablissementRepository) {
        this.menuMapper = menuMapper;
        this.menuRepository = menuRepository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public MenuResponse createMenu(MenuRequest request) {
        Menu menu = menuMapper.toEntity(request);
        Menu saved = menuRepository.save(menu);
        return menuMapper.toResponse(saved);
    }

    @Override
    public MenuResponse updateMenu(MenuRequest request, UUID trackingId) {
        Menu menu = menuRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le menu n'existe pas."));
        
        // Mise à jour de tous les champs
        menu.setNom(request.getNom());
        menu.setDescription(request.getDescription());
        menu.setPrix(request.getPrix());
        menu.setCategorie(request.getCategorie());
        menu.setTempsPreparation(request.getTempsPreparation());
        menu.setEtat(request.getEtat());
        menu.setStatut(request.getStatut());
        menu.setSpecial(request.isSpecial());

        Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
        menu.setEtablissement(etablissement);

        Menu updated = menuRepository.save(menu);
        return menuMapper.toResponse(updated);
    }

    @Override
    public void deleteMenu(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Menu menu = menuRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le menu n'existe pas."));

        menuRepository.delete(menu);
    }

    @Override
    public List<MenuResponse> listeMenus() {
        return menuRepository.findAll()
                .stream()
                .map(menuMapper::toResponse)
                .toList();
    }

    @Override
    public MenuResponse getMenu(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Menu menu = menuRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le menu n'existe pas."));

        return menuMapper.toResponse(menu);
    }
}
