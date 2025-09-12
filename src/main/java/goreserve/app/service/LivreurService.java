package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.LivreurRequest;
import goreserve.app.dto.LivreurResponse;

public interface LivreurService {

    LivreurResponse createLivreur(LivreurRequest request);

    LivreurResponse updateLivreur(LivreurRequest request, UUID trackingId);

    void deleteLivreur(UUID trackingId);

    List<LivreurResponse> listeLivreurs();

    LivreurResponse getLivreur(UUID trackingId);
    
    LivreurResponse getLivreurByUserId(UUID trackingId);
}
