package goreserve.app.mapper;


import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.PanierRequest;
import goreserve.app.dto.PanierResponse;
import goreserve.app.entity.Panier;
import goreserve.app.entity.PanierItem;
import goreserve.app.repository.PanierItemRepository;
import goreserve.app.repository.PanierRepository;
import goreserve.app.repository.UtilisateurRepository;


@Component
public class PanierMapper {
	
	private UtilisateurRepository utilisateurRepository;
	private PanierRepository panierRepository;
	private PanierItemRepository panierItemRepository;
	
	
	public PanierMapper(UtilisateurRepository utilisateurRepository,PanierRepository panierRepository,PanierItemRepository panierItemRepository) {
		this.utilisateurRepository = utilisateurRepository;
		this.panierRepository = panierRepository;
		this.panierItemRepository = panierItemRepository;
		
	}
	public Panier toEntity(PanierRequest pR) {
	    Panier p = new Panier();
	    p.setTrackingId(UUID.randomUUID());
	    p.setMontantTotal(pR.getMontantTotal());
	    p.setUtilisateur(
	        utilisateurRepository.findByTrackingId(pR.getUtilisateurTrackingId())
	            .orElseThrow(() -> new RuntimeException("L'identifiant utilisateur n'existe pas"))
	    );

	    // Prépare la liste d'items entités
	    if (pR.getItems() != null && !pR.getItems().isEmpty()) {
	        List<PanierItem> itemEntities = new ArrayList<>();
	        for (PanierItem dtoItem : pR.getItems()) {
	            PanierItem itemEntity = new PanierItem();
	            itemEntity.setTrackingId(UUID.randomUUID());
	            itemEntity.setTrackingIdMenu(dtoItem.getTrackingIdMenu());
	            itemEntity.setNom(dtoItem.getNom());
	            itemEntity.setPrix(dtoItem.getPrix());
	            itemEntity.setQuantite(dtoItem.getQuantite());
	            itemEntity.setImageURL(dtoItem.getImageURL());
	            // lie l'item au panier (côté owning)
	            itemEntity.setPanier(p);

	            itemEntities.add(itemEntity);
	        }
	        p.setItems(itemEntities);
	    } else {
	        p.setItems(List.of());
	    }

	    return p;
	}


	
	public PanierResponse toResponse(Panier p) {
		PanierResponse pR = new PanierResponse();
		pR.setItems(p.getItems());
		pR.setMontantTotal(p.getMontantTotal());
		pR.setUtilisateurEmail(p.getUtilisateur().getEmail());
		pR.setTrackingId(p.getTrackingId());
		return pR;
	}
}
