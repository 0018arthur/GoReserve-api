package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.ChambreRequest;
import goreserve.app.dto.ChambreResponse;
import goreserve.app.service.ChambreService;

@RestController
@RequestMapping("goreserve/v1/chambre/")
@CrossOrigin(origins = "*")
public class ChambreController {

    private final ChambreService chambreService;

    public ChambreController(ChambreService chambreService) {
        this.chambreService = chambreService;
    }

    @GetMapping
    public ResponseEntity<List<ChambreResponse>> getAllChambres() {
        List<ChambreResponse> list = chambreService.listeChambres();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<ChambreResponse> getChambre(@PathVariable("id") UUID trackingId) {
        ChambreResponse response = chambreService.getChambre(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ChambreResponse> createChambre(@RequestBody ChambreRequest request) {
        ChambreResponse response = chambreService.createChambre(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<ChambreResponse> updateChambre(@RequestBody ChambreRequest request, @PathVariable("id") UUID trackingId) {
        ChambreResponse response = chambreService.updateChambre(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteChambre(@PathVariable("id") UUID trackingId) {
        chambreService.deleteChambre(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

