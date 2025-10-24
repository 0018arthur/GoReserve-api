package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.RestaurantServiceRequest;
import goreserve.app.dto.RestaurantServiceResponse;

public interface RestaurantServiceService {

    RestaurantServiceResponse createRestaurantService(RestaurantServiceRequest request);

    RestaurantServiceResponse updateRestaurantService(RestaurantServiceRequest request, UUID trackingId);

    void deleteRestaurantService(UUID trackingId);

    List<RestaurantServiceResponse> listeRestaurantServices();

    RestaurantServiceResponse getRestaurantService(UUID trackingId);
    
    List<RestaurantServiceResponse> listeRestaurantServicesParEtablissement(UUID etablissementTrackingId);
}
