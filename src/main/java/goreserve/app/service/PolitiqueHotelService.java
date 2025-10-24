package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.PolitiqueHotelRequest;
import goreserve.app.dto.PolitiqueHotelResponse;

public interface PolitiqueHotelService {

    PolitiqueHotelResponse createPolitiqueHotel(PolitiqueHotelRequest request);

    PolitiqueHotelResponse updatePolitiqueHotel(PolitiqueHotelRequest request, UUID trackingId);

    void deletePolitiqueHotel(UUID trackingId);

    List<PolitiqueHotelResponse> listePolitiqueHotel();

    PolitiqueHotelResponse getPolitiqueHotel(UUID trackingId);
    
    List<PolitiqueHotelResponse> listePolitiqueHotelParEtablissement(UUID etablissementTrackingId);
}
