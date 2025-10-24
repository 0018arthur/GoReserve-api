package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.FactureReservationTableRequest;
import goreserve.app.dto.FactureReservationTableResponse;

public interface FactureReservationTableService {

    FactureReservationTableResponse createFactureReservationTable(FactureReservationTableRequest request);

    FactureReservationTableResponse updateFactureReservationTable(FactureReservationTableRequest request, UUID trackingId);

    void deleteFactureReservationTable(UUID trackingId);

    List<FactureReservationTableResponse> listeFactureReservationTable();

    FactureReservationTableResponse getFactureReservationTable(UUID trackingId);

    FactureReservationTableResponse getFactureByReservation(UUID reservationTrackingId);
}
