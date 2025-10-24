package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.ServiceReservationChambreRequest;
import goreserve.app.dto.ServiceReservationChambreResponse;
import goreserve.app.entity.ReservationChambre;
import goreserve.app.entity.ServiceReservationChambre;
import goreserve.app.mapper.ServiceReservationChambreMapper;
import goreserve.app.repository.ReservationChambreRepository;
import goreserve.app.repository.ServiceReservationChambreRepository;
import goreserve.app.service.ServiceReservationChambreService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class ServiceReservationChambreServiceImpl implements ServiceReservationChambreService {

    private final ServiceReservationChambreMapper serviceReservationChambreMapper;
    private final ServiceReservationChambreRepository serviceReservationChambreRepository;
    private final ReservationChambreRepository reservationChambreRepository;

    public ServiceReservationChambreServiceImpl(
            ServiceReservationChambreMapper serviceReservationChambreMapper,
            ServiceReservationChambreRepository serviceReservationChambreRepository,
            ReservationChambreRepository reservationChambreRepository) {
        this.serviceReservationChambreMapper = serviceReservationChambreMapper;
        this.serviceReservationChambreRepository = serviceReservationChambreRepository;
        this.reservationChambreRepository = reservationChambreRepository;
    }

    @Override
    public ServiceReservationChambreResponse createServiceReservationChambre(ServiceReservationChambreRequest request) {
        ServiceReservationChambre entity = serviceReservationChambreMapper.toEntity(request);
        entity.setTrackingId(UUID.randomUUID());

        // Vérifier que la réservation existe bien
        ReservationChambre reservation = reservationChambreRepository.findByTrackingId(request.getReservationChambreTrackingId())
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée pour l’identifiant fourni."));
        entity.setReservation(reservation);

        ServiceReservationChambre saved = serviceReservationChambreRepository.save(entity);
        return serviceReservationChambreMapper.toResponse(saved);
    }

    @Override
    public ServiceReservationChambreResponse updateServiceReservationChambre(ServiceReservationChambreRequest request, UUID trackingId) {
        ServiceReservationChambre existing = serviceReservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service de réservation avec l’identifiant fourni n’existe pas."));

        // Mise à jour des champs
        existing.setNom(request.getNom());
        existing.setPrix(request.getPrix());
        existing.setNombreJours(request.getNombreJours());
        existing.setTotal(request.getTotal());

        // Mise à jour de la réservation associée
        if (request.getReservationChambreTrackingId() != null) {
            ReservationChambre reservation = reservationChambreRepository.findByTrackingId(request.getReservationChambreTrackingId())
                    .orElseThrow(() -> new RuntimeException("Réservation non trouvée pour l’identifiant fourni."));
            existing.setReservation(reservation);
        }

        ServiceReservationChambre updated = serviceReservationChambreRepository.save(existing);
        return serviceReservationChambreMapper.toResponse(updated);
    }

    @Override
    public void deleteServiceReservationChambre(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        ServiceReservationChambre entity = serviceReservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service de réservation avec l’identifiant fourni n’existe pas."));

        serviceReservationChambreRepository.delete(entity);
    }

    @Override
    public List<ServiceReservationChambreResponse> listeServiceReservationChambre() {
        return serviceReservationChambreRepository.findAll()
                .stream()
                .map(serviceReservationChambreMapper::toResponse)
                .toList();
    }

    @Override
    public ServiceReservationChambreResponse getServiceReservationChambre(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        ServiceReservationChambre entity = serviceReservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le service de réservation avec l’identifiant fourni n’existe pas."));
        return serviceReservationChambreMapper.toResponse(entity);
    }
}
