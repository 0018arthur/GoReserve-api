package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.ReservationTableRequest;
import goreserve.app.dto.ReservationTableResponse;
import goreserve.app.service.ReservationTableService;

@RestController
@RequestMapping("goreserve/v1/reservationTable/")
@CrossOrigin(origins = "*")
public class ReservationTableController {

    private final ReservationTableService reservationTableService;

    public ReservationTableController(ReservationTableService reservationTableService) {
        this.reservationTableService = reservationTableService;
    }

    @GetMapping
    public ResponseEntity<List<ReservationTableResponse>> getAllReservations() {
        List<ReservationTableResponse> list = reservationTableService.listeReservationTable();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<ReservationTableResponse> getReservation(@PathVariable("id") UUID trackingId) {
        ReservationTableResponse response = reservationTableService.getReservationTable(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ReservationTableResponse> createReservation(@RequestBody ReservationTableRequest request) {
        ReservationTableResponse response = reservationTableService.createReservationTable(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<ReservationTableResponse> updateReservation(@RequestBody ReservationTableRequest request, @PathVariable("id") UUID trackingId) {
        ReservationTableResponse response = reservationTableService.updateReservationTable(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable("id") UUID trackingId) {
        reservationTableService.deleteReservationTable(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
