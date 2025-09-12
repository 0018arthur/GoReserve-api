package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.EtablissementRequest;
import goreserve.app.dto.EtablissementResponse;

public interface EtablissementService {

    EtablissementResponse createEtablissement(EtablissementRequest request);

    EtablissementResponse updateEtablissement(EtablissementRequest request, UUID trackingId);

    void deleteEtablissement(UUID trackingId);

    List<EtablissementResponse> listeEtablissements();

    EtablissementResponse getEtablissement(UUID trackingId);
    
    public List<EtablissementResponse> listeEtablissementParGerant(UUID porteurDeProjetTrackingId);
}

