package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.ServiceReservationChambreRequest;
import goreserve.app.dto.ServiceReservationChambreResponse;

public interface ServiceReservationChambreService {

    ServiceReservationChambreResponse createServiceReservationChambre(ServiceReservationChambreRequest request);

    ServiceReservationChambreResponse updateServiceReservationChambre(ServiceReservationChambreRequest request, UUID trackingId);

    void deleteServiceReservationChambre(UUID trackingId);

    List<ServiceReservationChambreResponse> listeServiceReservationChambre();

    ServiceReservationChambreResponse getServiceReservationChambre(UUID trackingId);
}
