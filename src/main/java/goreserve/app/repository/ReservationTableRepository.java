package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.ReservationTable;

public interface ReservationTableRepository extends JpaRepository<ReservationTable, Long> {
    
    @Query("SELECT rt FROM ReservationTable rt WHERE rt.trackingId = :x")
    Optional<ReservationTable> findByTrackingId(@Param("x") UUID trackingId);
}
