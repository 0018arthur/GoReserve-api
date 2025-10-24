package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.RestaurantServiceRequest;
import goreserve.app.dto.RestaurantServiceResponse;
import goreserve.app.service.RestaurantServiceService;

@RestController
@RequestMapping("goreserve/v1/restaurantService/")
@CrossOrigin(origins = "*")
public class RestaurantServiceController {

    private final RestaurantServiceService restaurantServiceService;

    public RestaurantServiceController(RestaurantServiceService restaurantServiceService) {
        this.restaurantServiceService = restaurantServiceService;
    }

    // Récupérer tous les services de restaurant
    @GetMapping
    public ResponseEntity<List<RestaurantServiceResponse>> getAllRestaurantServices() {
        List<RestaurantServiceResponse> list = restaurantServiceService.listeRestaurantServices();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // Récupérer un service par trackingId
    @GetMapping("{id}")
    public ResponseEntity<RestaurantServiceResponse> getRestaurantService(@PathVariable("id") UUID trackingId) {
        RestaurantServiceResponse response = restaurantServiceService.getRestaurantService(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Créer un service
    @PostMapping
    public ResponseEntity<RestaurantServiceResponse> createRestaurantService(@RequestBody RestaurantServiceRequest request) {
        RestaurantServiceResponse response = restaurantServiceService.createRestaurantService(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Mettre à jour un service
    @PutMapping("{id}")
    public ResponseEntity<RestaurantServiceResponse> updateRestaurantService(@RequestBody RestaurantServiceRequest request,
                                                                             @PathVariable("id") UUID trackingId) {
        RestaurantServiceResponse response = restaurantServiceService.updateRestaurantService(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Supprimer un service
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteRestaurantService(@PathVariable("id") UUID trackingId) {
        restaurantServiceService.deleteRestaurantService(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // Récupérer tous les services pour un établissement donné
    @GetMapping("etablissement/{trackingId}")
    public ResponseEntity<List<RestaurantServiceResponse>> getRestaurantServicesByEtablissement(
            @PathVariable("trackingId") UUID etablissementTrackingId) {
        List<RestaurantServiceResponse> list = restaurantServiceService.listeRestaurantServicesParEtablissement(etablissementTrackingId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
