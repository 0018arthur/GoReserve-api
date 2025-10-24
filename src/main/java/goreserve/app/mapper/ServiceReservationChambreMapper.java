package goreserve.app.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.ServiceReservationChambreRequest;
import goreserve.app.dto.ServiceReservationChambreResponse;
import goreserve.app.entity.ReservationChambre;
import goreserve.app.entity.ServiceReservationChambre;
import goreserve.app.entity.HotelService;
import goreserve.app.repository.ReservationChambreRepository;
import goreserve.app.repository.HotelServiceRepository;

@Component
public class ServiceReservationChambreMapper {

    private final ReservationChambreRepository reservationChambreRepository;
    private final HotelServiceRepository hotelServiceRepository;

    public ServiceReservationChambreMapper(
            ReservationChambreRepository reservationChambreRepository,
            HotelServiceRepository hotelServiceRepository) {
        this.reservationChambreRepository = reservationChambreRepository;
        this.hotelServiceRepository = hotelServiceRepository;
    }

    // ---------- Request -> Entity ----------
    public ServiceReservationChambre toEntity(ServiceReservationChambreRequest req) {
        ServiceReservationChambre s = new ServiceReservationChambre();
        s.setTrackingId(UUID.randomUUID());

        s.setNom(req.getNom());
        s.setPrix(req.getPrix());
        s.setNombreJours(req.getNombreJours());
        s.setTotal(req.getTotal());

        // Lier la réservation
        if (req.getReservationChambreTrackingId() != null) {
            ReservationChambre reservation = reservationChambreRepository.findByTrackingId(req.getReservationChambreTrackingId())
                    .orElseThrow(() -> new RuntimeException("Réservation non trouvée pour l'identifiant fourni."));
            s.setReservation(reservation);
        } else {
            throw new RuntimeException("Le trackingId de la réservation est requis.");
        }

        // Lier le service hôtel
        if (req.getServiceTrackingId() != null) {
            HotelService hotelService = hotelServiceRepository.findByTrackingId(req.getServiceTrackingId())
                    .orElseThrow(() -> new RuntimeException("Service hôtel non trouvé pour l'identifiant fourni."));
            s.setHotelService(hotelService);
        } else {
            throw new RuntimeException("Le trackingId du service hôtel est requis.");
        }

        return s;
    }

    // ---------- Entity -> Response ----------
    public ServiceReservationChambreResponse toResponse(ServiceReservationChambre s) {
        ServiceReservationChambreResponse res = new ServiceReservationChambreResponse();
        res.setTrackingId(s.getTrackingId());
        res.setServiceTrackingId(
                s.getHotelService() != null ? s.getHotelService().getTrackingId() : null
        );
        res.setReservationChambreTrackingId(
                s.getReservation() != null ? s.getReservation().getTrackingId() : null
        );

        res.setNom(s.getNom());
        res.setPrix(s.getPrix());
        res.setNombreJours(s.getNombreJours());
        res.setTotal(s.getTotal());

        return res;
    }
}
