package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.ServiceReservationChambre;

public interface ServiceReservationChambreRepository extends JpaRepository<ServiceReservationChambre, Long> {
    
    @Query("SELECT s FROM ServiceReservationChambre s WHERE s.trackingId = :x")
    Optional<ServiceReservationChambre> findByTrackingId(@Param("x") UUID trackingId);
}
