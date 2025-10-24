package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.RestaurantServiceRequest;
import goreserve.app.dto.RestaurantServiceResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.RestaurantService;
import goreserve.app.mapper.RestaurantServiceMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.RestaurantServiceRepository;
import goreserve.app.service.RestaurantServiceService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class RestaurantServiceServiceImpl implements RestaurantServiceService {

    private final RestaurantServiceMapper restaurantServiceMapper;
    private final RestaurantServiceRepository restaurantServiceRepository;
    private final EtablissementRepository etablissementRepository;

    public RestaurantServiceServiceImpl(
            RestaurantServiceMapper restaurantServiceMapper,
            RestaurantServiceRepository restaurantServiceRepository,
            EtablissementRepository etablissementRepository) {
        this.restaurantServiceMapper = restaurantServiceMapper;
        this.restaurantServiceRepository = restaurantServiceRepository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public RestaurantServiceResponse createRestaurantService(RestaurantServiceRequest request) {
        RestaurantService rs = restaurantServiceMapper.toEntity(request);
        RestaurantService saved = restaurantServiceRepository.save(rs);
        return restaurantServiceMapper.toResponse(saved);
    }

    @Override
    public RestaurantServiceResponse updateRestaurantService(RestaurantServiceRequest request, UUID trackingId) {
        RestaurantService rs = restaurantServiceRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service restaurant n'existe pas."));

        // Mise à jour des champs
        rs.setNom(request.getNom());
        rs.setDescription(request.getDescription());
        rs.setTypePrix(request.getTypePrix());
        rs.setDisponibilite(request.getDisponibilite());
        rs.setStatut(request.getStatut());
        rs.setReservationRequise(request.isReservationRequise());

        if (request.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
            rs.setEtablissement(etablissement);
        }

        RestaurantService updated = restaurantServiceRepository.save(rs);
        return restaurantServiceMapper.toResponse(updated);
    }

    @Override
    public void deleteRestaurantService(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        RestaurantService rs = restaurantServiceRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service restaurant n'existe pas."));

        restaurantServiceRepository.delete(rs);
    }

    @Override
    public List<RestaurantServiceResponse> listeRestaurantServices() {
        return restaurantServiceRepository.findAll()
                .stream()
                .map(restaurantServiceMapper::toResponse)
                .toList();
    }

    @Override
    public RestaurantServiceResponse getRestaurantService(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        RestaurantService rs = restaurantServiceRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service restaurant n'existe pas."));

        return restaurantServiceMapper.toResponse(rs);
    }

    @Override
    public List<RestaurantServiceResponse> listeRestaurantServicesParEtablissement(UUID etablissementTrackingId) {
        Etablissement etablissement = etablissementRepository.findByTrackingId(etablissementTrackingId)
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));

        List<RestaurantService> services = restaurantServiceRepository.findAllByEtablissementTrackingId(etablissement.getTrackingId());
        return services.stream()
                .map(restaurantServiceMapper::toResponse)
                .toList();
    }
}
