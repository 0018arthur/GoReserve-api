package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.PolitiqueHotel;

public interface PolitiqueHotelRepository extends JpaRepository<PolitiqueHotel, Long> {

    @Query("SELECT p FROM PolitiqueHotel p WHERE p.trackingId = :x")
    Optional<PolitiqueHotel> findByTrackingId(@Param("x") UUID trackingId);

    @Query("SELECT p FROM PolitiqueHotel p WHERE p.etablissement.trackingId = :etabId")
    List<PolitiqueHotel> findAllByEtablissementTrackingId(@Param("etabId") UUID etablissementTrackingId);
}
