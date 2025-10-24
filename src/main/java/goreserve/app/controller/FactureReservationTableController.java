package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.FactureReservationTableRequest;
import goreserve.app.dto.FactureReservationTableResponse;
import goreserve.app.service.FactureReservationTableService;

@RestController
@RequestMapping("goreserve/v1/factureReservationTable/")
@CrossOrigin(origins = "*")
public class FactureReservationTableController {

    private final FactureReservationTableService factureReservationTableService;

    public FactureReservationTableController(FactureReservationTableService factureReservationTableService) {
        this.factureReservationTableService = factureReservationTableService;
    }

    @GetMapping
    public ResponseEntity<List<FactureReservationTableResponse>> getAllFactures() {
        List<FactureReservationTableResponse> list = factureReservationTableService.listeFactureReservationTable();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<FactureReservationTableResponse> getFacture(@PathVariable("id") UUID trackingId) {
        FactureReservationTableResponse response = factureReservationTableService.getFactureReservationTable(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @GetMapping("reservation/{reservationId}")
    public ResponseEntity<FactureReservationTableResponse> getFactureByReservation(@PathVariable("reservationId") UUID reservationId) {
        FactureReservationTableResponse response = factureReservationTableService.getFactureByReservation(reservationId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<FactureReservationTableResponse> createFacture(@RequestBody FactureReservationTableRequest request) {
        FactureReservationTableResponse response = factureReservationTableService.createFactureReservationTable(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<FactureReservationTableResponse> updateFacture(
            @RequestBody FactureReservationTableRequest request,
            @PathVariable("id") UUID trackingId) {

        FactureReservationTableResponse response = factureReservationTableService.updateFactureReservationTable(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteFacture(@PathVariable("id") UUID trackingId) {
        factureReservationTableService.deleteFactureReservationTable(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
