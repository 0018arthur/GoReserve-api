package goreserve.app.controller;


import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.ReservationChambreRequest;
import goreserve.app.dto.ReservationChambreResponse;
import goreserve.app.service.ReservationChambreService;


@RestController
@RequestMapping("goreserve/v1/reservationChambre/")
@CrossOrigin(origins = "*")
public class ReservationChambreController {

    private final ReservationChambreService reservationChambreService;

    public ReservationChambreController(ReservationChambreService reservationChambreService) {
        this.reservationChambreService = reservationChambreService;
    }

    @GetMapping
    public ResponseEntity<List<ReservationChambreResponse>> getAllReservations() {
        List<ReservationChambreResponse> list = reservationChambreService.listeReservationChambre();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<ReservationChambreResponse> getReservation(@PathVariable("id") UUID trackingId) {
        ReservationChambreResponse response = reservationChambreService.getReservationChambre(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ReservationChambreResponse> createReservation(@RequestBody ReservationChambreRequest request) {
        ReservationChambreResponse response = reservationChambreService.createReservationChambre(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<ReservationChambreResponse> updateReservation(@RequestBody ReservationChambreRequest request, @PathVariable("id") UUID trackingId) {
        ReservationChambreResponse response = reservationChambreService.updateReservationChambre(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable("id") UUID trackingId) {
        reservationChambreService.deleteReservationChambre(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    
    @PostMapping("checkin/{trackingId}")
    public ResponseEntity<String> checkIn(@PathVariable UUID trackingId) {
        String message = reservationChambreService.checkIn(trackingId);
        return ResponseEntity.ok(message);
    }
    
    @GetMapping("gerant/{gerantId}")
    public ResponseEntity<List<ReservationChambreResponse>> getReservationsByGerant(@PathVariable UUID gerantId) {
        List<ReservationChambreResponse> list = reservationChambreService.getReservationsByGerant(gerantId);
        return ResponseEntity.ok(list);
    }


}

