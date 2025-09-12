package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import goreserve.app.dto.PieceIdentiteRequest;
import goreserve.app.dto.PieceIdentiteResponse;
import goreserve.app.service.PieceIdentiteService;

@RestController
@RequestMapping("goreserve/v1/pieceIdentite/")
@CrossOrigin(origins = "*")
public class PieceIdentiteController {
	
	private PieceIdentiteService pieceIdentiteService;
	
	public PieceIdentiteController(PieceIdentiteService pieceIdentiteService) {
		this.pieceIdentiteService = pieceIdentiteService;
	}
	
	@GetMapping()
	public ResponseEntity<List<PieceIdentiteResponse>> getPieceIdentite(){
		List<PieceIdentiteResponse> pr = pieceIdentiteService.listePieceIdentite();
		return new ResponseEntity<>(pr, HttpStatus.OK);
	}
	
	@PostMapping()
	public ResponseEntity<PieceIdentiteResponse> createPieceIdentite(@RequestBody PieceIdentiteRequest pieceIdentiteRequest){
		PieceIdentiteResponse pr = pieceIdentiteService.createPieceIdentite(pieceIdentiteRequest);
		return new ResponseEntity<>(pr, HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<PieceIdentiteResponse> updatePieceIdentite(@RequestBody PieceIdentiteRequest pieceIdentiteRequest, @PathVariable("id") UUID trackingId){
		PieceIdentiteResponse pr = pieceIdentiteService.updatePieceIdentite(pieceIdentiteRequest, trackingId);
		return new ResponseEntity<>(pr, HttpStatus.OK);
		
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<Void> deletePieceIdentite(@PathVariable("id") UUID trackingId){
		pieceIdentiteService.deletePieceIdentite(trackingId);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@GetMapping("utilisateur/{id}")
	public ResponseEntity<PieceIdentiteResponse> getPieceIdentiteByUtilisateur(@PathVariable("id") UUID utilisateurId) {
	    PieceIdentiteResponse pr = pieceIdentiteService.getByUtilisateurId(utilisateurId);
	    return new ResponseEntity<>(pr, HttpStatus.OK);
	}

}
