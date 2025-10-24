package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.HeuresTravail;

public interface HeuresTravailRepository extends JpaRepository<HeuresTravail, Long> {
    
    @Query("SELECT h FROM HeuresTravail h WHERE h.trackingId = :x")
    Optional<HeuresTravail> findByTrackingId(@Param("x") UUID trackingId);
    
    @Query("SELECT h FROM HeuresTravail h WHERE h.etablissement.trackingId = :etabId")
    List<HeuresTravail> findAllByEtablissementTrackingId(@Param("etabId") UUID etablissementTrackingId);
}
