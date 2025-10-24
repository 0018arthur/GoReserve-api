package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.PolitiqueRestaurantRequest;
import goreserve.app.dto.PolitiqueRestaurantResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.PolitiqueRestaurant;
import goreserve.app.mapper.PolitiqueRestaurantMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.PolitiqueRestaurantRepository;
import goreserve.app.service.PolitiqueRestaurantService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class PolitiqueRestaurantServiceImpl implements PolitiqueRestaurantService {

    private final PolitiqueRestaurantMapper mapper;
    private final PolitiqueRestaurantRepository repository;
    private final EtablissementRepository etablissementRepository;

    public PolitiqueRestaurantServiceImpl(
            PolitiqueRestaurantMapper mapper,
            PolitiqueRestaurantRepository repository,
            EtablissementRepository etablissementRepository) {
        this.mapper = mapper;
        this.repository = repository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public PolitiqueRestaurantResponse createPolitiqueRestaurant(PolitiqueRestaurantRequest request) {
        PolitiqueRestaurant pr = mapper.toEntity(request);
        PolitiqueRestaurant saved = repository.save(pr);
        return mapper.toResponse(saved);
    }

    @Override
    public PolitiqueRestaurantResponse updatePolitiqueRestaurant(PolitiqueRestaurantRequest request, UUID trackingId) {
        PolitiqueRestaurant pr = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La politique n'existe pas."));

        // Mise à jour de tous les champs
        pr.setTitre(request.getTitre());
        pr.setCategorie(request.getCategorie());
        pr.setDescription(request.getDescription());
        pr.setContenu(request.getContenu());
        pr.setPriorite(request.getPriorite());
        pr.setApplicableA(request.getApplicableA());
        pr.setDateEffet(request.getDateEffet());
        pr.setDateExpiration(request.getDateExpiration());
        pr.setStatut(request.getStatut());

        if (request.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
            pr.setEtablissement(etablissement);
        }

        PolitiqueRestaurant updated = repository.save(pr);
        return mapper.toResponse(updated);
    }

    @Override
    public void deletePolitiqueRestaurant(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        PolitiqueRestaurant pr = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La politique n'existe pas."));

        repository.delete(pr);
    }

    @Override
    public List<PolitiqueRestaurantResponse> listePolitiqueRestaurant() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public PolitiqueRestaurantResponse getPolitiqueRestaurant(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        PolitiqueRestaurant pr = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La politique n'existe pas."));

        return mapper.toResponse(pr);
    }

    @Override
    public List<PolitiqueRestaurantResponse> listePolitiqueRestaurantParEtablissement(UUID etablissementTrackingId) {
        Etablissement etablissement = etablissementRepository.findByTrackingId(etablissementTrackingId)
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));

        List<PolitiqueRestaurant> politiques = repository.findAllByEtablissementTrackingId(etablissement.getTrackingId());
        return politiques.stream()
                .map(mapper::toResponse)
                .toList();
    }
}
