package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.HotelServiceRequest;
import goreserve.app.dto.HotelServiceResponse;

public interface HotelServiceService {

    HotelServiceResponse createHotelService(HotelServiceRequest request);

    HotelServiceResponse updateHotelService(HotelServiceRequest request, UUID trackingId);

    void deleteHotelService(UUID trackingId);

    List<HotelServiceResponse> listeHotelServices();

    HotelServiceResponse getHotelService(UUID trackingId);
    
    List<HotelServiceResponse> listeHotelServicesParEtablissement(UUID etablissementTrackingId);
}
