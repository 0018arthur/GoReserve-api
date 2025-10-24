package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.CommandeRequest;
import goreserve.app.dto.CommandeResponse;

public interface CommandeService {

    CommandeResponse createCommande(CommandeRequest request);

    CommandeResponse updateCommande(UUID trackingId, CommandeRequest request);

    void deleteCommande(UUID trackingId);

    List<CommandeResponse> listeCommande();

    CommandeResponse getCommande(UUID trackingId);
}

