package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.EquipementHotelRequest;
import goreserve.app.dto.EquipementHotelResponse;

public interface EquipementHotelService {

    EquipementHotelResponse createEquipementHotel(EquipementHotelRequest request);

    EquipementHotelResponse updateEquipementHotel(EquipementHotelRequest request, UUID trackingId);

    void deleteEquipementHotel(UUID trackingId);

    List<EquipementHotelResponse> listeEquipementHotel();

    EquipementHotelResponse getEquipementHotel(UUID trackingId);
    
    List<EquipementHotelResponse> listeEquipementHotelParEtablissement(UUID etablissementTrackingId);
}
