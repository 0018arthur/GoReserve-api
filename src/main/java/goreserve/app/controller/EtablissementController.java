package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.EtablissementRequest;
import goreserve.app.dto.EtablissementResponse;
import goreserve.app.service.EtablissementService;

@RestController
@RequestMapping("goreserve/v1/etablissement/")
@CrossOrigin(origins = "*")
public class EtablissementController {

    private final EtablissementService etablissementService;

    public EtablissementController(EtablissementService etablissementService) {
        this.etablissementService = etablissementService;
    }

    @GetMapping
    public ResponseEntity<List<EtablissementResponse>> getAllEtablissements() {
        List<EtablissementResponse> list = etablissementService.listeEtablissements();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<EtablissementResponse> getEtablissement(@PathVariable("id") UUID trackingId) {
        EtablissementResponse response = etablissementService.getEtablissement(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<EtablissementResponse> createEtablissement(@RequestBody EtablissementRequest request) {
        EtablissementResponse response = etablissementService.createEtablissement(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<EtablissementResponse> updateEtablissement(@RequestBody EtablissementRequest request, @PathVariable("id") UUID trackingId) {
        EtablissementResponse response = etablissementService.updateEtablissement(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteEtablissement(@PathVariable("id") UUID trackingId) {
        etablissementService.deleteEtablissement(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    
    @GetMapping("gerant/{id}")
	public ResponseEntity<List<EtablissementResponse>> getEtablissementsByGerant(@PathVariable("id") UUID utilisateurTrackingId){
		List<EtablissementResponse> er = etablissementService.listeEtablissementParGerant(utilisateurTrackingId);
		return new ResponseEntity<>(er, HttpStatus.OK);
	}
}
