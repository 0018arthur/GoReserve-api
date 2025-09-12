package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.Chambre;


public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    
    @Query("SELECT c FROM Chambre c WHERE c.trackingId = :x")
    Optional<Chambre> findByTrackingId(@Param("x") UUID trackingId);
}

