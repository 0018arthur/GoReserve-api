package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.HotelServiceRequest;
import goreserve.app.dto.HotelServiceResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.HotelService;
import goreserve.app.mapper.HotelServiceMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.HotelServiceRepository;
import goreserve.app.service.HotelServiceService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class HotelServiceServiceImpl implements HotelServiceService {

    private final HotelServiceMapper hotelServiceMapper;
    private final HotelServiceRepository hotelServiceRepository;
    private final EtablissementRepository etablissementRepository;

    public HotelServiceServiceImpl(
            HotelServiceMapper hotelServiceMapper,
            HotelServiceRepository hotelServiceRepository,
            EtablissementRepository etablissementRepository) {
        this.hotelServiceMapper = hotelServiceMapper;
        this.hotelServiceRepository = hotelServiceRepository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public HotelServiceResponse createHotelService(HotelServiceRequest request) {
        HotelService hs = hotelServiceMapper.toEntity(request);
        HotelService saved = hotelServiceRepository.save(hs);
        return hotelServiceMapper.toResponse(saved);
    }

    @Override
    public HotelServiceResponse updateHotelService(HotelServiceRequest request, UUID trackingId) {
        HotelService hs = hotelServiceRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service hôtel n'existe pas."));

        // Mise à jour des champs
        hs.setNom(request.getNom());
        hs.setCategorie(request.getCategorie());
        hs.setDescription(request.getDescription());
        hs.setTypePrix(request.getTypePrix());
        hs.setPrix(request.getPrix());
        hs.setDuree(request.getDuree());
        hs.setDisponibilite(request.getDisponibilite());
        hs.setStatut(request.getStatut());
        hs.setReservationRequise(request.isReservationRequise());

        if (request.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
            hs.setEtablissement(etablissement);
        }

        HotelService updated = hotelServiceRepository.save(hs);
        return hotelServiceMapper.toResponse(updated);
    }

    @Override
    public void deleteHotelService(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        HotelService hs = hotelServiceRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service hôtel n'existe pas."));

        hotelServiceRepository.delete(hs);
    }

    @Override
    public List<HotelServiceResponse> listeHotelServices() {
        return hotelServiceRepository.findAll()
                .stream()
                .map(hotelServiceMapper::toResponse)
                .toList();
    }

    @Override
    public HotelServiceResponse getHotelService(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        HotelService hs = hotelServiceRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service hôtel n'existe pas."));

        return hotelServiceMapper.toResponse(hs);
    }

    @Override
    public List<HotelServiceResponse> listeHotelServicesParEtablissement(UUID etablissementTrackingId) {
        Etablissement etablissement = etablissementRepository.findByTrackingId(etablissementTrackingId)
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));

        List<HotelService> services = hotelServiceRepository.findAllByEtablissementTrackingId(etablissement.getTrackingId());
        return services.stream()
                .map(hotelServiceMapper::toResponse)
                .toList();
    }
}
