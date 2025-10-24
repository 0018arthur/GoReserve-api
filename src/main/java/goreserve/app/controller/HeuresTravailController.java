package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.HeuresTravailRequest;
import goreserve.app.dto.HeuresTravailResponse;
import goreserve.app.service.HeuresTravailService;

@RestController
@RequestMapping("goreserve/v1/heuresTravail/")
@CrossOrigin(origins = "*")
public class HeuresTravailController {

    private final HeuresTravailService heuresTravailService;

    public HeuresTravailController(HeuresTravailService heuresTravailService) {
        this.heuresTravailService = heuresTravailService;
    }

    @GetMapping
    public ResponseEntity<List<HeuresTravailResponse>> getAllHeuresTravail() {
        List<HeuresTravailResponse> list = heuresTravailService.listeHeuresTravail();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<HeuresTravailResponse> getHeuresTravail(@PathVariable("id") UUID trackingId) {
        HeuresTravailResponse response = heuresTravailService.getHeuresTravail(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<HeuresTravailResponse> createHeuresTravail(@RequestBody HeuresTravailRequest request) {
        HeuresTravailResponse response = heuresTravailService.createHeuresTravail(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<HeuresTravailResponse> updateHeuresTravail(@RequestBody HeuresTravailRequest request,
                                                                      @PathVariable("id") UUID trackingId) {
        HeuresTravailResponse response = heuresTravailService.updateHeuresTravail(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteHeuresTravail(@PathVariable("id") UUID trackingId) {
        heuresTravailService.deleteHeuresTravail(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    
    @GetMapping("etablissement/{trackingId}")
    public ResponseEntity<List<HeuresTravailResponse>> getHeuresTravailByEtablissement(
            @PathVariable("trackingId") UUID etablissementTrackingId) {
        List<HeuresTravailResponse> list = heuresTravailService.listeHeuresTravailParEtablissement(etablissementTrackingId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

}
