package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.EquipementHotel;

public interface EquipementHotelRepository extends JpaRepository<EquipementHotel, Long> {

    @Query("SELECT e FROM EquipementHotel e WHERE e.trackingId = :x")
    Optional<EquipementHotel> findByTrackingId(@Param("x") UUID trackingId);

    @Query("SELECT e FROM EquipementHotel e WHERE e.etablissement.trackingId = :etabId")
    List<EquipementHotel> findAllByEtablissementTrackingId(@Param("etabId") UUID etablissementTrackingId);
}
