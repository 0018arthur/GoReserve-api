package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.PolitiqueHotelRequest;
import goreserve.app.dto.PolitiqueHotelResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.PolitiqueHotel;
import goreserve.app.mapper.PolitiqueHotelMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.PolitiqueHotelRepository;
import goreserve.app.service.PolitiqueHotelService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class PolitiqueHotelServiceImpl implements PolitiqueHotelService {

    private final PolitiqueHotelMapper mapper;
    private final PolitiqueHotelRepository repository;
    private final EtablissementRepository etablissementRepository;

    public PolitiqueHotelServiceImpl(
            PolitiqueHotelMapper mapper,
            PolitiqueHotelRepository repository,
            EtablissementRepository etablissementRepository) {
        this.mapper = mapper;
        this.repository = repository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public PolitiqueHotelResponse createPolitiqueHotel(PolitiqueHotelRequest request) {
        PolitiqueHotel ph = mapper.toEntity(request);
        PolitiqueHotel saved = repository.save(ph);
        return mapper.toResponse(saved);
    }

    @Override
    public PolitiqueHotelResponse updatePolitiqueHotel(PolitiqueHotelRequest request, UUID trackingId) {
        PolitiqueHotel ph = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La politique hotel n'existe pas."));

        // Mise à jour de tous les champs
        ph.setTitre(request.getTitre());
        ph.setCategorie(request.getCategorie());
        ph.setDescription(request.getDescription());
        ph.setContenu(request.getContenu());
        ph.setPriorite(request.getPriorite());
        ph.setApplicableA(request.getApplicableA());
        ph.setDateEffet(request.getDateEffet());
        ph.setDateExpiration(request.getDateExpiration());
        ph.setStatut(request.getStatut());

        if (request.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
            ph.setEtablissement(etablissement);
        }

        PolitiqueHotel updated = repository.save(ph);
        return mapper.toResponse(updated);
    }

    @Override
    public void deletePolitiqueHotel(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        PolitiqueHotel ph = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La politique hotel n'existe pas."));

        repository.delete(ph);
    }

    @Override
    public List<PolitiqueHotelResponse> listePolitiqueHotel() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public PolitiqueHotelResponse getPolitiqueHotel(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        PolitiqueHotel ph = repository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La politique hotel n'existe pas."));

        return mapper.toResponse(ph);
    }

    @Override
    public List<PolitiqueHotelResponse> listePolitiqueHotelParEtablissement(UUID etablissementTrackingId) {
        Etablissement etablissement = etablissementRepository.findByTrackingId(etablissementTrackingId)
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));

        List<PolitiqueHotel> politiques = repository.findAllByEtablissementTrackingId(etablissement.getTrackingId());
        return politiques.stream()
                .map(mapper::toResponse)
                .toList();
    }
}
