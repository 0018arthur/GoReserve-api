package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.PolitiqueRestaurantRequest;
import goreserve.app.dto.PolitiqueRestaurantResponse;
import goreserve.app.service.PolitiqueRestaurantService;

@RestController
@RequestMapping("goreserve/v1/politiqueRestaurant/")
@CrossOrigin(origins = "*")
public class PolitiqueRestaurantController {

    private final PolitiqueRestaurantService service;

    public PolitiqueRestaurantController(PolitiqueRestaurantService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PolitiqueRestaurantResponse>> getAllPolitiqueRestaurant() {
        List<PolitiqueRestaurantResponse> list = service.listePolitiqueRestaurant();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<PolitiqueRestaurantResponse> getPolitiqueRestaurant(@PathVariable("id") UUID trackingId) {
        PolitiqueRestaurantResponse response = service.getPolitiqueRestaurant(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PolitiqueRestaurantResponse> createPolitiqueRestaurant(@RequestBody PolitiqueRestaurantRequest request) {
        PolitiqueRestaurantResponse response = service.createPolitiqueRestaurant(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<PolitiqueRestaurantResponse> updatePolitiqueRestaurant(
            @RequestBody PolitiqueRestaurantRequest request,
            @PathVariable("id") UUID trackingId) {
        PolitiqueRestaurantResponse response = service.updatePolitiqueRestaurant(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletePolitiqueRestaurant(@PathVariable("id") UUID trackingId) {
        service.deletePolitiqueRestaurant(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("etablissement/{trackingId}")
    public ResponseEntity<List<PolitiqueRestaurantResponse>> getPolitiqueRestaurantByEtablissement(
            @PathVariable("trackingId") UUID etablissementTrackingId) {
        List<PolitiqueRestaurantResponse> list = service.listePolitiqueRestaurantParEtablissement(etablissementTrackingId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
