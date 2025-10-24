package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.HeuresTravailRequest;
import goreserve.app.dto.HeuresTravailResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.HeuresTravail;
import goreserve.app.mapper.HeuresTravailMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.HeuresTravailRepository;
import goreserve.app.service.HeuresTravailService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class HeuresTravailServiceImpl implements HeuresTravailService {

    private final HeuresTravailMapper heuresTravailMapper;
    private final HeuresTravailRepository heuresTravailRepository;
    private final EtablissementRepository etablissementRepository;

    public HeuresTravailServiceImpl(
            HeuresTravailMapper heuresTravailMapper,
            HeuresTravailRepository heuresTravailRepository,
            EtablissementRepository etablissementRepository) {
        this.heuresTravailMapper = heuresTravailMapper;
        this.heuresTravailRepository = heuresTravailRepository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public HeuresTravailResponse createHeuresTravail(HeuresTravailRequest request) {
        HeuresTravail ht = heuresTravailMapper.toEntity(request);
        HeuresTravail saved = heuresTravailRepository.save(ht);
        return heuresTravailMapper.toResponse(saved);
    }

    @Override
    public HeuresTravailResponse updateHeuresTravail(HeuresTravailRequest request, UUID trackingId) {
        HeuresTravail ht = heuresTravailRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'horaire n'existe pas."));

        // Mise à jour de tous les champs
        ht.setJourSemaine(request.getJourSemaine());
        ht.setHeureOuverture(request.getHeureOuverture());
        ht.setHeureFermeture(request.getHeureFermeture());
        ht.setEstFerme(request.isEstFerme());

        if (request.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
            ht.setEtablissement(etablissement);
        }

        HeuresTravail updated = heuresTravailRepository.save(ht);
        return heuresTravailMapper.toResponse(updated);
    }

    @Override
    public void deleteHeuresTravail(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        HeuresTravail ht = heuresTravailRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'horaire n'existe pas."));

        heuresTravailRepository.delete(ht);
    }

    @Override
    public List<HeuresTravailResponse> listeHeuresTravail() {
        return heuresTravailRepository.findAll()
                .stream()
                .map(heuresTravailMapper::toResponse)
                .toList();
    }

    @Override
    public HeuresTravailResponse getHeuresTravail(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        HeuresTravail ht = heuresTravailRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'horaire n'existe pas."));

        return heuresTravailMapper.toResponse(ht);
    }
    
    @Override
    public List<HeuresTravailResponse> listeHeuresTravailParEtablissement(UUID etablissementTrackingId) {
        Etablissement etablissement = etablissementRepository.findByTrackingId(etablissementTrackingId)
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));

        List<HeuresTravail> horaires = heuresTravailRepository.findAllByEtablissementTrackingId(etablissement.getTrackingId());
        return horaires.stream()
                .map(heuresTravailMapper::toResponse)
                .toList();
    }
}
