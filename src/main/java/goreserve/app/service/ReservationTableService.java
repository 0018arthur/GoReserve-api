package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.ReservationTableRequest;
import goreserve.app.dto.ReservationTableResponse;

public interface ReservationTableService {

    ReservationTableResponse createReservationTable(ReservationTableRequest request);

    ReservationTableResponse updateReservationTable(ReservationTableRequest request, UUID trackingId);

    void deleteReservationTable(UUID trackingId);

    List<ReservationTableResponse> listeReservationTable();

    ReservationTableResponse getReservationTable(UUID trackingId);
}
