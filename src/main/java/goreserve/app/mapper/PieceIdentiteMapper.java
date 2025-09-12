package goreserve.app.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import goreserve.app.dto.PieceIdentiteRequest;
import goreserve.app.dto.PieceIdentiteResponse;
import goreserve.app.entity.ImagePieceIdentite;
import goreserve.app.entity.PieceIdentite;
import goreserve.app.repository.UtilisateurRepository;



@Component
public class PieceIdentiteMapper {
	
	private UtilisateurRepository utilisateurRepository;
	
	public PieceIdentiteMapper(UtilisateurRepository utilisateurRepository) {
		this.utilisateurRepository = utilisateurRepository;
	}
	
	public PieceIdentite toEntity(PieceIdentiteRequest pR) {
		PieceIdentite p = new PieceIdentite();
		p.setTypeDePieceIdentite(pR.getTypeDePieceIdentite());
		p.setNumeroDePieceIdentite(pR.getNumeroDePieceIdentite());
		p.setUtilisateur(utilisateurRepository.findByTrackingId(pR.getUtilisateurTrackingId()).orElseThrow(()-> new RuntimeException("L'identifiant n'existe pas")));
		p.setTrackingId(UUID.randomUUID());
		return p;
	}
	
	public PieceIdentiteResponse toResponse(PieceIdentite p) {
		PieceIdentiteResponse pR = new PieceIdentiteResponse();
		pR.setTypeDePieceIdentite(p.getTypeDePieceIdentite());
		pR.setNumeroDePieceIdentite(p.getNumeroDePieceIdentite());
		pR.setTrackingId(p.getTrackingId());
		if (p.getImagesPieceIdentite() != null && !p.getImagesPieceIdentite().isEmpty()) {
	        pR.setImageUrls(p.getImagesPieceIdentite().stream()
	                .map(ImagePieceIdentite::getUrl)
	                .collect(Collectors.toList()));
	    } else {
	        pR.setImageUrls(List.of()); 
	    }
		return pR;
	}

}
