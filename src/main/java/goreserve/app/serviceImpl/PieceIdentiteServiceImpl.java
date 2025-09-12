package goreserve.app.serviceImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.PieceIdentiteRequest;
import goreserve.app.dto.PieceIdentiteResponse;
import goreserve.app.entity.ImagePieceIdentite;
import goreserve.app.entity.PieceIdentite;
import goreserve.app.entity.Utilisateur;
import goreserve.app.mapper.PieceIdentiteMapper;
import goreserve.app.repository.ImagePieceIdentiteRepository;
import goreserve.app.repository.PieceIdentiteRepository;
import goreserve.app.service.PieceIdentiteService;
import jakarta.transaction.Transactional;


@Transactional
@Service
public class PieceIdentiteServiceImpl implements PieceIdentiteService{
	
	private PieceIdentiteMapper pieceIdentiteMapper;
	private PieceIdentiteRepository pieceIdentiteRepository;
	private ImagePieceIdentiteRepository imagePieceIdentiteRepository;
	
	public PieceIdentiteServiceImpl(PieceIdentiteMapper pieceIdentiteMapper, PieceIdentiteRepository pieceIdentiteRepository, ImagePieceIdentiteRepository imagePieceIdentiteRepository) {
		this.pieceIdentiteMapper = pieceIdentiteMapper;
		this.pieceIdentiteRepository = pieceIdentiteRepository;
		this.imagePieceIdentiteRepository = imagePieceIdentiteRepository;
	}
	
	public PieceIdentiteResponse createPieceIdentite(PieceIdentiteRequest pieceIdentiteRequest) {
		PieceIdentite p = pieceIdentiteMapper.toEntity(pieceIdentiteRequest);
		PieceIdentite pr = pieceIdentiteRepository.save(p);
		return pieceIdentiteMapper.toResponse(pr);
	}
	
	public PieceIdentiteResponse updatePieceIdentite(PieceIdentiteRequest pR, UUID trackingId) {
		PieceIdentite p = pieceIdentiteRepository.findByTrackingId(trackingId).orElseThrow(()-> new RuntimeException("L'identifiant n'existe pas"));
		p.setTypeDePieceIdentite(pR.getTypeDePieceIdentite());
		p.setNumeroDePieceIdentite(pR.getNumeroDePieceIdentite());
		PieceIdentite pr = pieceIdentiteRepository.save(p);
		return pieceIdentiteMapper.toResponse(pr);
	}
	
	public void deletePieceIdentite(UUID trackingId) {
	    if (trackingId == null) {
	        throw new RuntimeException("La pièce d'identité n'existe pas");
	    }

	    PieceIdentite p = pieceIdentiteRepository.findByTrackingId(trackingId)
	            .orElseThrow(() -> new RuntimeException("L'identifiant n'existe pas"));

	    //Récupérer toutes les images liées
	    List<ImagePieceIdentite> images = imagePieceIdentiteRepository.findByPieceIdentite(p);

	    //Supprimer les fichiers physiques
	    for (ImagePieceIdentite img : images) {
	        try {
	            Path filePath = Paths.get("src/main/resources/static" + img.getUrl());
	            Files.deleteIfExists(filePath);
	        } catch (IOException e) {
	            System.err.println("Erreur suppression fichier : " + e.getMessage());
	        }
	    }

	    //Supprimer les enregistrements en base
	    imagePieceIdentiteRepository.deleteAll(images);

	    //Supprimer la pièce d’identité
	    pieceIdentiteRepository.delete(p);
	}

	
	public List<PieceIdentiteResponse> listePieceIdentite(){
		return pieceIdentiteRepository.findAll()
				.stream()
				.map(pieceIdentiteMapper::toResponse)
				.toList();
	}
	
	public PieceIdentiteResponse getPieceIdentite(UUID trackingId) {
		if(trackingId == null) {
			throw new RuntimeException("La piece d'identite n'existe pas");
		}
		PieceIdentite p = pieceIdentiteRepository.findByTrackingId(trackingId).orElseThrow(()-> new RuntimeException("L'identifiant n'existe pas"));
		return pieceIdentiteMapper.toResponse(p);
	}
	
	public PieceIdentiteResponse getByUtilisateurId(UUID trackingId) {
		PieceIdentite p = pieceIdentiteRepository.findByUtilisateurId(trackingId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable avec l'id : " + trackingId));
		return pieceIdentiteMapper.toResponse(p);
    }

}
