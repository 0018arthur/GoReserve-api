package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.HotelServiceRequest;
import goreserve.app.dto.HotelServiceResponse;
import goreserve.app.service.HotelServiceService;

@RestController
@RequestMapping("goreserve/v1/hotelService/")
@CrossOrigin(origins = "*")
public class HotelServiceController {

    private final HotelServiceService hotelServiceService;

    public HotelServiceController(HotelServiceService hotelServiceService) {
        this.hotelServiceService = hotelServiceService;
    }

    // Récupérer tous les services d'hôtel
    @GetMapping
    public ResponseEntity<List<HotelServiceResponse>> getAllHotelServices() {
        List<HotelServiceResponse> list = hotelServiceService.listeHotelServices();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // Récupérer un service par trackingId
    @GetMapping("{id}")
    public ResponseEntity<HotelServiceResponse> getHotelService(@PathVariable("id") UUID trackingId) {
        HotelServiceResponse response = hotelServiceService.getHotelService(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Créer un service
    @PostMapping
    public ResponseEntity<HotelServiceResponse> createHotelService(@RequestBody HotelServiceRequest request) {
        HotelServiceResponse response = hotelServiceService.createHotelService(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Mettre à jour un service
    @PutMapping("{id}")
    public ResponseEntity<HotelServiceResponse> updateHotelService(@RequestBody HotelServiceRequest request,
                                                                   @PathVariable("id") UUID trackingId) {
        HotelServiceResponse response = hotelServiceService.updateHotelService(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Supprimer un service
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteHotelService(@PathVariable("id") UUID trackingId) {
        hotelServiceService.deleteHotelService(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // Récupérer tous les services pour un établissement donné
    @GetMapping("etablissement/{trackingId}")
    public ResponseEntity<List<HotelServiceResponse>> getHotelServicesByEtablissement(
            @PathVariable("trackingId") UUID etablissementTrackingId) {
        List<HotelServiceResponse> list = hotelServiceService.listeHotelServicesParEtablissement(etablissementTrackingId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
