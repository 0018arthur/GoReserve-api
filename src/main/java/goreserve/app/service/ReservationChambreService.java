package goreserve.app.service;
import java.util.List;
import java.util.UUID;

import goreserve.app.dto.ReservationChambreRequest;
import goreserve.app.dto.ReservationChambreResponse;


public interface ReservationChambreService {

    ReservationChambreResponse createReservationChambre(ReservationChambreRequest request);

    ReservationChambreResponse updateReservationChambre(ReservationChambreRequest request, UUID trackingId);

    void deleteReservationChambre(UUID trackingId);

    List<ReservationChambreResponse> listeReservationChambre();

    ReservationChambreResponse getReservationChambre(UUID trackingId);
    
    String checkIn(UUID trackingId);
    
    List<ReservationChambreResponse> getReservationsByGerant(UUID gerantId);

}
