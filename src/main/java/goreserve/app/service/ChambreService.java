package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.ChambreRequest;
import goreserve.app.dto.ChambreResponse;

public interface ChambreService {

    ChambreResponse createChambre(ChambreRequest request);

    ChambreResponse updateChambre(ChambreRequest request, UUID trackingId);

    void deleteChambre(UUID trackingId);

    List<ChambreResponse> listeChambres();

    ChambreResponse getChambre(UUID trackingId);
}

