package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.Etablissement;

public interface EtablissementRepository extends JpaRepository<Etablissement, Long> {
    
    @Query("SELECT e FROM Etablissement e WHERE e.trackingId = :x")
    Optional<Etablissement> findByTrackingId(@Param("x") UUID trackingId);
    
    @Query("SELECT e FROM Etablissement e WHERE e.gerant.trackingId = :trackingId")
	List<Etablissement> findByGerantTrackingId(@Param("trackingId") UUID trackingId);
}
