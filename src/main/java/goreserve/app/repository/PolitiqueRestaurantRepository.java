package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.PolitiqueRestaurant;

public interface PolitiqueRestaurantRepository extends JpaRepository<PolitiqueRestaurant, Long> {

    @Query("SELECT p FROM PolitiqueRestaurant p WHERE p.trackingId = :x")
    Optional<PolitiqueRestaurant> findByTrackingId(@Param("x") UUID trackingId);

    @Query("SELECT p FROM PolitiqueRestaurant p WHERE p.etablissement.trackingId = :etabId")
    List<PolitiqueRestaurant> findAllByEtablissementTrackingId(@Param("etabId") UUID etablissementTrackingId);
}
