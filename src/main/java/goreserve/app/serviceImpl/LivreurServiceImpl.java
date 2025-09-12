package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.LivreurRequest;
import goreserve.app.dto.LivreurResponse;
import goreserve.app.entity.Livreur;
import goreserve.app.entity.Utilisateur;
import goreserve.app.mapper.LivreurMapper;
import goreserve.app.repository.LivreurRepository;
import goreserve.app.service.LivreurService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class LivreurServiceImpl implements LivreurService {

    private final LivreurMapper livreurMapper;
    private final LivreurRepository livreurRepository;

    public LivreurServiceImpl(
            LivreurMapper livreurMapper,
            LivreurRepository livreurRepository) {
        this.livreurMapper = livreurMapper;
        this.livreurRepository = livreurRepository;
    }

    @Override
    public LivreurResponse createLivreur(LivreurRequest request) {
        Livreur livreur = livreurMapper.toEntity(request);
        Livreur saved = livreurRepository.save(livreur);
        return livreurMapper.toResponse(saved);
    }

    @Override
    public LivreurResponse updateLivreur(LivreurRequest request, UUID trackingId) {
        Livreur livreur = livreurRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le livreur n'existe pas."));

        livreur.setMatriculeVehicule(request.getMatriculeVehicule());
        livreur.setMoyenTransport(request.getMoyenTransport());
        livreur.setDisponibilite(request.isDisponibilite());

        Livreur updated = livreurRepository.save(livreur);
        return livreurMapper.toResponse(updated);
    }

    @Override
    public void deleteLivreur(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Livreur livreur = livreurRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le livreur n'existe pas."));

        livreurRepository.delete(livreur);
    }

    @Override
    public List<LivreurResponse> listeLivreurs() {
        return livreurRepository.findAll()
                .stream()
                .map(livreurMapper::toResponse)
                .toList();
    }

    @Override
    public LivreurResponse getLivreur(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        Livreur livreur = livreurRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le livreur n'existe pas."));

        return livreurMapper.toResponse(livreur);
    }
    
    @Override
    public LivreurResponse getLivreurByUserId(UUID trackingId) {
    	Livreur livreur = livreurRepository.findByUtilisateurId(trackingId)
                .orElseThrow(() -> new RuntimeException("Le livreur n'existe pas."));

        return livreurMapper.toResponse(livreur);
    }
}
