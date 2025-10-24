package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.EquipementHotelRequest;
import goreserve.app.dto.EquipementHotelResponse;
import goreserve.app.service.EquipementHotelService;

@RestController
@RequestMapping("goreserve/v1/equipementHotel/")
@CrossOrigin(origins = "*")
public class EquipementHotelController {

    private final EquipementHotelService service;

    public EquipementHotelController(EquipementHotelService service) {
        this.service = service;
    }

    // Récupérer tous les équipements hotel
    @GetMapping
    public ResponseEntity<List<EquipementHotelResponse>> getAllEquipementHotel() {
        List<EquipementHotelResponse> list = service.listeEquipementHotel();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // Récupérer un équipement hotel par trackingId
    @GetMapping("{id}")
    public ResponseEntity<EquipementHotelResponse> getEquipementHotel(@PathVariable("id") UUID trackingId) {
        EquipementHotelResponse response = service.getEquipementHotel(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Créer un équipement hotel
    @PostMapping
    public ResponseEntity<EquipementHotelResponse> createEquipementHotel(@RequestBody EquipementHotelRequest request) {
        EquipementHotelResponse response = service.createEquipementHotel(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Mettre à jour un équipement hotel
    @PutMapping("{id}")
    public ResponseEntity<EquipementHotelResponse> updateEquipementHotel(
            @RequestBody EquipementHotelRequest request,
            @PathVariable("id") UUID trackingId) {
        EquipementHotelResponse response = service.updateEquipementHotel(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Supprimer un équipement hotel
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteEquipementHotel(@PathVariable("id") UUID trackingId) {
        service.deleteEquipementHotel(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // Récupérer tous les équipements pour un établissement donné
    @GetMapping("etablissement/{trackingId}")
    public ResponseEntity<List<EquipementHotelResponse>> getEquipementHotelByEtablissement(
            @PathVariable("trackingId") UUID etablissementTrackingId) {
        List<EquipementHotelResponse> list = service.listeEquipementHotelParEtablissement(etablissementTrackingId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
