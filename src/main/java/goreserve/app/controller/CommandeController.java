package goreserve.app.controller;


import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.CommandeRequest;
import goreserve.app.dto.CommandeResponse;
import goreserve.app.service.CommandeService;

@RestController
@RequestMapping("goreserve/v1/commande/")
@CrossOrigin(origins = "*")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @GetMapping
    public ResponseEntity<List<CommandeResponse>> getAllCommandes() {
        List<CommandeResponse> list = commandeService.listeCommande();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<CommandeResponse> getCommande(@PathVariable("id") UUID trackingId) {
        CommandeResponse response = commandeService.getCommande(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CommandeResponse> createCommande(@RequestBody CommandeRequest request) {
        CommandeResponse response = commandeService.createCommande(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<CommandeResponse> updateCommande(@PathVariable("id") UUID trackingId, @RequestBody CommandeRequest request) {
        CommandeResponse response = commandeService.updateCommande(trackingId, request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteCommande(@PathVariable("id") UUID trackingId) {
        commandeService.deleteCommande(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

