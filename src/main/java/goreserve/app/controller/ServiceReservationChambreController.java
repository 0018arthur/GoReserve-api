package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.ServiceReservationChambreRequest;
import goreserve.app.dto.ServiceReservationChambreResponse;
import goreserve.app.service.ServiceReservationChambreService;

@RestController
@RequestMapping("goreserve/v1/serviceReservationChambre/")
@CrossOrigin(origins = "*")
public class ServiceReservationChambreController {

    private final ServiceReservationChambreService serviceReservationChambreService;

    public ServiceReservationChambreController(ServiceReservationChambreService serviceReservationChambreService) {
        this.serviceReservationChambreService = serviceReservationChambreService;
    }

    @GetMapping
    public ResponseEntity<List<ServiceReservationChambreResponse>> getAllServices() {
        List<ServiceReservationChambreResponse> list = serviceReservationChambreService.listeServiceReservationChambre();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<ServiceReservationChambreResponse> getService(@PathVariable("id") UUID trackingId) {
        ServiceReservationChambreResponse response = serviceReservationChambreService.getServiceReservationChambre(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ServiceReservationChambreResponse> createService(@RequestBody ServiceReservationChambreRequest request) {
        ServiceReservationChambreResponse response = serviceReservationChambreService.createServiceReservationChambre(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<ServiceReservationChambreResponse> updateService(@RequestBody ServiceReservationChambreRequest request, @PathVariable("id") UUID trackingId) {
        ServiceReservationChambreResponse response = serviceReservationChambreService.updateServiceReservationChambre(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteService(@PathVariable("id") UUID trackingId) {
        serviceReservationChambreService.deleteServiceReservationChambre(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
