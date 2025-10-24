package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.FactureReservationTable;
import goreserve.app.entity.ReservationTable;

public interface FactureReservationTableRepository extends JpaRepository<FactureReservationTable, Long> {

    @Query("SELECT f FROM FactureReservationTable f WHERE f.trackingId = :x")
    Optional<FactureReservationTable> findByTrackingId(@Param("x") UUID trackingId);

    Optional<FactureReservationTable> findByReservationTable(ReservationTable reservation);
}
