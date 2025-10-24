package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.ReservationChambre;


public interface ReservationChambreRepository extends JpaRepository<ReservationChambre, Long> {
    
    @Query("SELECT rc FROM ReservationChambre rc WHERE rc.trackingId = :x")
    Optional<ReservationChambre> findByTrackingId(@Param("x") UUID trackingId);
    
    @Query(" SELECT r FROM ReservationChambre r WHERE r.chambre.etablissement.gerant.trackingId = :gerantId")
    List<ReservationChambre> findByGerantTrackingId(@Param("gerantId") UUID gerantId);

}
