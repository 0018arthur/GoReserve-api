package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.PolitiqueHotelRequest;
import goreserve.app.dto.PolitiqueHotelResponse;
import goreserve.app.service.PolitiqueHotelService;

@RestController
@RequestMapping("goreserve/v1/politiqueHotel/")
@CrossOrigin(origins = "*")
public class PolitiqueHotelController {

    private final PolitiqueHotelService service;

    public PolitiqueHotelController(PolitiqueHotelService service) {
        this.service = service;
    }

    // Récupérer toutes les politiques hotel
    @GetMapping
    public ResponseEntity<List<PolitiqueHotelResponse>> getAllPolitiqueHotel() {
        List<PolitiqueHotelResponse> list = service.listePolitiqueHotel();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // Récupérer une politique hotel par trackingId
    @GetMapping("{id}")
    public ResponseEntity<PolitiqueHotelResponse> getPolitiqueHotel(@PathVariable("id") UUID trackingId) {
        PolitiqueHotelResponse response = service.getPolitiqueHotel(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Créer une politique hotel
    @PostMapping
    public ResponseEntity<PolitiqueHotelResponse> createPolitiqueHotel(@RequestBody PolitiqueHotelRequest request) {
        PolitiqueHotelResponse response = service.createPolitiqueHotel(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Mettre à jour une politique hotel
    @PutMapping("{id}")
    public ResponseEntity<PolitiqueHotelResponse> updatePolitiqueHotel(
            @RequestBody PolitiqueHotelRequest request,
            @PathVariable("id") UUID trackingId) {
        PolitiqueHotelResponse response = service.updatePolitiqueHotel(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Supprimer une politique hotel
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletePolitiqueHotel(@PathVariable("id") UUID trackingId) {
        service.deletePolitiqueHotel(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // Récupérer toutes les politiques pour un établissement donné
    @GetMapping("etablissement/{trackingId}")
    public ResponseEntity<List<PolitiqueHotelResponse>> getPolitiqueHotelByEtablissement(
            @PathVariable("trackingId") UUID etablissementTrackingId) {
        List<PolitiqueHotelResponse> list = service.listePolitiqueHotelParEtablissement(etablissementTrackingId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
