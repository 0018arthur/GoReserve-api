package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.HotelService;

public interface HotelServiceRepository extends JpaRepository<HotelService, Long> {
    
    @Query("SELECT h FROM HotelService h WHERE h.trackingId = :x")
    Optional<HotelService> findByTrackingId(@Param("x") UUID trackingId);
    
    @Query("SELECT h FROM HotelService h WHERE h.etablissement.trackingId = :etabId")
    List<HotelService> findAllByEtablissementTrackingId(@Param("etabId") UUID etablissementTrackingId);
}
