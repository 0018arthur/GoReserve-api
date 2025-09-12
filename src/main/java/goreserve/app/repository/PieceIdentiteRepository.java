package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.PieceIdentite;


public interface PieceIdentiteRepository extends JpaRepository<PieceIdentite, Long>{
	
	@Query("SELECT pi FROM PieceIdentite pi WHERE pi.trackingId= :x")
	Optional<PieceIdentite> findByTrackingId(@Param("x") UUID trackingId);
	
	@Query("SELECT pi FROM PieceIdentite pi WHERE pi.utilisateur.trackingId= :x")
	Optional<PieceIdentite> findByUtilisateurId(@Param("x") UUID trackingId);
}
