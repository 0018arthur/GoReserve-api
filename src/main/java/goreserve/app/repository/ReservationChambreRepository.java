package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.ReservationChambre;


public interface ReservationChambreRepository extends JpaRepository<ReservationChambre, Long> {
    
    @Query("SELECT rc FROM ReservationChambre rc WHERE rc.trackingId = :x")
    Optional<ReservationChambre> findByTrackingId(@Param("x") UUID trackingId);
}
