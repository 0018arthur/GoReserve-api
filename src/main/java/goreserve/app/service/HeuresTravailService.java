package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.HeuresTravailRequest;
import goreserve.app.dto.HeuresTravailResponse;

public interface HeuresTravailService {

    HeuresTravailResponse createHeuresTravail(HeuresTravailRequest request);

    HeuresTravailResponse updateHeuresTravail(HeuresTravailRequest request, UUID trackingId);

    void deleteHeuresTravail(UUID trackingId);

    List<HeuresTravailResponse> listeHeuresTravail();

    HeuresTravailResponse getHeuresTravail(UUID trackingId);
    
    List<HeuresTravailResponse> listeHeuresTravailParEtablissement(UUID etablissementTrackingId);
}
