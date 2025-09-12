package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.Livreur;
import goreserve.app.entity.PieceIdentite;

public interface LivreurRepository extends JpaRepository<Livreur, Long> {

    @Query("SELECT l FROM Livreur l WHERE l.trackingId = :x")
    Optional<Livreur> findByTrackingId(@Param("x") UUID trackingId);
    
    @Query("SELECT l FROM Livreur l WHERE l.utilisateur.trackingId= :x")
	Optional<Livreur> findByUtilisateurId(@Param("x") UUID trackingId);
}
