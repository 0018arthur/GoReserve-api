package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.LivreurRequest;
import goreserve.app.dto.LivreurResponse;
import goreserve.app.dto.RegisterUserRequest;
import goreserve.app.entity.Utilisateur;
import goreserve.app.service.LivreurService;

@RestController
@RequestMapping("goreserve/v1/livreur/")
@CrossOrigin(origins = "*")
public class LivreurController {

    private final LivreurService livreurService;

    public LivreurController(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @GetMapping
    public ResponseEntity<List<LivreurResponse>> getAllLivreurs() {
        List<LivreurResponse> list = livreurService.listeLivreurs();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<LivreurResponse> getLivreur(@PathVariable("id") UUID trackingId) {
        LivreurResponse response = livreurService.getLivreur(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<LivreurResponse> createLivreur(@RequestBody LivreurRequest request) {
        LivreurResponse response = livreurService.createLivreur(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<LivreurResponse> updateLivreur(@RequestBody LivreurRequest request, @PathVariable("id") UUID trackingId) {
        LivreurResponse response = livreurService.updateLivreur(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteLivreur(@PathVariable("id") UUID trackingId) {
        livreurService.deleteLivreur(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    
    @GetMapping("getLivreurByUserId/{id}")
    public ResponseEntity<LivreurResponse> getLivreurUserById(@PathVariable("id") UUID trackingId) {
        LivreurResponse response = livreurService.getLivreurByUserId(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
