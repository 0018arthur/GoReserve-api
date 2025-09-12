package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.PieceIdentiteRequest;
import goreserve.app.dto.PieceIdentiteResponse;



public interface PieceIdentiteService {
	
	public PieceIdentiteResponse createPieceIdentite(PieceIdentiteRequest pieceIdentiteRequest);
	
	public PieceIdentiteResponse updatePieceIdentite(PieceIdentiteRequest pieceIdentiteRequest, UUID trackingId);
	
	public void deletePieceIdentite(UUID trackingId);
	
	public List<PieceIdentiteResponse> listePieceIdentite();
	
	public PieceIdentiteResponse getPieceIdentite(UUID trackingId);
	
	public PieceIdentiteResponse getByUtilisateurId(UUID trackingId);
}
