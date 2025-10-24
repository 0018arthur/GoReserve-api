package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.EquipementHotelRequest;
import goreserve.app.dto.EquipementHotelResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.EquipementHotel;
import goreserve.app.mapper.EquipementHotelMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.EquipementHotelRepository;
import goreserve.app.service.EquipementHotelService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class EquipementHotelServiceImpl implements EquipementHotelService {

    private final EquipementHotelMapper mapper;
    private final EquipementHotelRepository repository;
    private final EtablissementRepository etablissementRepository;

    public EquipementHotelServiceImpl(
            EquipementHotelMapper mapper,
            EquipementHotelRepository repository,
            EtablissementRepository etablissementRepository) {
        this.mapper = mapper;
        this.repository = repository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public EquipementHotelResponse createEquipementHotel(EquipementHotelRequest request) {
        EquipementHotel eh = mapper.toEntity(request);
        EquipementHotel saved = repository.save(eh);
        return mapper.toResponse(saved);
    }

    @Override
    public EquipementHotelResponse updateEquipementHotel(EquipementHotelRequest request, UUID trackingId) {
        EquipementHotel eh = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'équipement hotel n'existe pas."));

        // Mise à jour de tous les champs
        eh.setNom(request.getNom());
        eh.setCategorie(request.getCategorie());
        eh.setDescription(request.getDescription());
        eh.setQuantite(request.getQuantite());
        eh.setLocalisation(request.getLocalisation());
        eh.setStatut(request.getStatut());

        if (request.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
            eh.setEtablissement(etablissement);
        }

        EquipementHotel updated = repository.save(eh);
        return mapper.toResponse(updated);
    }

    @Override
    public void deleteEquipementHotel(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        EquipementHotel eh = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'équipement hotel n'existe pas."));

        repository.delete(eh);
    }

    @Override
    public List<EquipementHotelResponse> listeEquipementHotel() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public EquipementHotelResponse getEquipementHotel(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        EquipementHotel eh = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'équipement hotel n'existe pas."));

        return mapper.toResponse(eh);
    }

    @Override
    public List<EquipementHotelResponse> listeEquipementHotelParEtablissement(UUID etablissementTrackingId) {
        Etablissement etablissement = etablissementRepository.findByTrackingId(etablissementTrackingId)
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));

        List<EquipementHotel> equipements = repository.findAllByEtablissementTrackingId(etablissement.getTrackingId());
        return equipements.stream()
                .map(mapper::toResponse)
                .toList();
    }
}
