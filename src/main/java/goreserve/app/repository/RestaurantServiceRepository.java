package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.RestaurantService;

public interface RestaurantServiceRepository extends JpaRepository<RestaurantService, Long> {
    
    @Query("SELECT r FROM RestaurantService r WHERE r.trackingId = :x")
    Optional<RestaurantService> findByTrackingId(@Param("x") UUID trackingId);
    
    @Query("SELECT r FROM RestaurantService r WHERE r.etablissement.trackingId = :etabId")
    List<RestaurantService> findAllByEtablissementTrackingId(@Param("etabId") UUID etablissementTrackingId);
}
