package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.ChambreRequest;
import goreserve.app.dto.ChambreResponse;
import goreserve.app.entity.Chambre;
import goreserve.app.entity.Etablissement;
import goreserve.app.mapper.ChambreMapper;
import goreserve.app.repository.ChambreRepository;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.service.ChambreService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class ChambreServiceImpl implements ChambreService {

    private final ChambreMapper chambreMapper;
    private final ChambreRepository chambreRepository;
    private final EtablissementRepository etablissementRepository;

    public ChambreServiceImpl(
            ChambreMapper chambreMapper,
            ChambreRepository chambreRepository,
            EtablissementRepository etablissementRepository) {
        this.chambreMapper = chambreMapper;
        this.chambreRepository = chambreRepository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public ChambreResponse createChambre(ChambreRequest request) {
        Chambre chambre = chambreMapper.toEntity(request);
        Chambre saved = chambreRepository.save(chambre);
        return chambreMapper.toResponse(saved);
    }

    @Override
    public ChambreResponse updateChambre(ChambreRequest request, UUID trackingId) {
        Chambre chambre = chambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La chambre n'existe pas."));

        // Mise à jour de tous les champs
        chambre.setNumero(request.getNumero());
        chambre.setType(request.getType());
        chambre.setPrixParNuit(request.getPrixParNuit());
        chambre.setPrixReservation(request.getPrixReservation());
        chambre.setEtat(request.getEtat());
        chambre.setStatut(request.getStatut());
        chambre.setCapacite(request.getCapacite());
        chambre.setDescription(request.getDescription());
        chambre.setSurface(request.getSurface());
        chambre.setEtage(request.getEtage());
        chambre.setVue(request.getVue());
        chambre.setWifi(request.isWifi());

        Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
        chambre.setEtablissement(etablissement);

        Chambre updated = chambreRepository.save(chambre);
        return chambreMapper.toResponse(updated);
    }

    @Override
    public void deleteChambre(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Chambre chambre = chambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La chambre n'existe pas."));

        chambreRepository.delete(chambre);
    }

    @Override
    public List<ChambreResponse> listeChambres() {
        return chambreRepository.findAll()
                .stream()
                .map(chambreMapper::toResponse)
                .toList();
    }

    @Override
    public ChambreResponse getChambre(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Chambre chambre = chambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La chambre n'existe pas."));

        return chambreMapper.toResponse(chambre);
    }
}
