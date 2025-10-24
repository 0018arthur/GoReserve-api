package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.EtablissementRequest;
import goreserve.app.dto.EtablissementResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.mapper.EtablissementMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.service.EtablissementService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class EtablissementServiceImpl implements EtablissementService {

    private final EtablissementMapper etablissementMapper;
    private final EtablissementRepository etablissementRepository;

    public EtablissementServiceImpl(
            EtablissementMapper etablissementMapper,
            EtablissementRepository etablissementRepository) {
        this.etablissementMapper = etablissementMapper;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public EtablissementResponse createEtablissement(EtablissementRequest request) {
        Etablissement etablissement = etablissementMapper.toEntity(request);
        Etablissement saved = etablissementRepository.save(etablissement);
        return etablissementMapper.toResponse(saved);
    }

    @Override
    public EtablissementResponse updateEtablissement(EtablissementRequest request, UUID trackingId) {
        Etablissement etablissement = etablissementRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'établissement n'existe pas."));

        etablissement.setNom(request.getNom());
        etablissement.setType(request.getType());
        etablissement.setCategorie(request.getCategorie());
        etablissement.setLocalisation(request.getLocalisation());
        etablissement.setContact(request.getContact());
        etablissement.setReservationTable(request.isReservationTable());


        Etablissement updated = etablissementRepository.save(etablissement);
        return etablissementMapper.toResponse(updated);
    }

    @Override
    public void deleteEtablissement(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Etablissement etablissement = etablissementRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'établissement n'existe pas."));

        etablissementRepository.delete(etablissement);
    }

    @Override
    public List<EtablissementResponse> listeEtablissements() {
        return etablissementRepository.findAll()
                .stream()
                .map(etablissementMapper::toResponse)
                .toList();
    }

    @Override
    public EtablissementResponse getEtablissement(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Etablissement etablissement = etablissementRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("L'établissement n'existe pas."));

        return etablissementMapper.toResponse(etablissement);
    }
    
    @Override
    public List<EtablissementResponse> listeEtablissementParGerant(UUID utilisateurTrackingId){
		return etablissementRepository.findByGerantTrackingId(utilisateurTrackingId)				
				.stream()
				.map(etablissementMapper::toResponse)
				.toList();
	}
}

