package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.ReservationChambreRequest;
import goreserve.app.dto.ReservationChambreResponse;
import goreserve.app.entity.ReservationChambre;
import goreserve.app.mapper.ReservationChambreMapper;
import goreserve.app.repository.ReservationChambreRepository;
import goreserve.app.service.ReservationChambreService;
import jakarta.transaction.Transactional;


@Transactional
@Service
public class ReservationChambreServiceImpl implements ReservationChambreService {

    private final ReservationChambreMapper reservationChambreMapper;
    private final ReservationChambreRepository reservationChambreRepository;


    public ReservationChambreServiceImpl(
            ReservationChambreMapper reservationChambreMapper,
            ReservationChambreRepository reservationChambreRepository) {
        this.reservationChambreMapper = reservationChambreMapper;
        this.reservationChambreRepository = reservationChambreRepository;

    }

    @Override
    public ReservationChambreResponse createReservationChambre(ReservationChambreRequest request) {
        ReservationChambre r = reservationChambreMapper.toEntity(request);
        ReservationChambre saved = reservationChambreRepository.save(r);
        return reservationChambreMapper.toResponse(saved);
    }

    @Override
    public ReservationChambreResponse updateReservationChambre(ReservationChambreRequest request, UUID trackingId) {
        ReservationChambre r = reservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation n'existe pas."));

        r.setDateDebut(request.getDateDebut());
        r.setDateFin(request.getDateFin());

        ReservationChambre updated = reservationChambreRepository.save(r);
        return reservationChambreMapper.toResponse(updated);
    }

    @Override
    public void deleteReservationChambre(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        ReservationChambre r = reservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation n'existe pas."));

        reservationChambreRepository.delete(r);
    }

    @Override
    public List<ReservationChambreResponse> listeReservationChambre() {
        return reservationChambreRepository.findAll()
                .stream()
                .map(reservationChambreMapper::toResponse)
                .toList();
    }

    @Override
    public ReservationChambreResponse getReservationChambre(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        ReservationChambre r = reservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation n'existe pas."));
        return reservationChambreMapper.toResponse(r);
    }
}
