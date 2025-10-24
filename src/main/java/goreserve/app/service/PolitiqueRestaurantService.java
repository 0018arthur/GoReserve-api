package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.PolitiqueRestaurantRequest;
import goreserve.app.dto.PolitiqueRestaurantResponse;

public interface PolitiqueRestaurantService {

    PolitiqueRestaurantResponse createPolitiqueRestaurant(PolitiqueRestaurantRequest request);

    PolitiqueRestaurantResponse updatePolitiqueRestaurant(PolitiqueRestaurantRequest request, UUID trackingId);

    void deletePolitiqueRestaurant(UUID trackingId);

    List<PolitiqueRestaurantResponse> listePolitiqueRestaurant();

    PolitiqueRestaurantResponse getPolitiqueRestaurant(UUID trackingId);
    
    List<PolitiqueRestaurantResponse> listePolitiqueRestaurantParEtablissement(UUID etablissementTrackingId);
}
