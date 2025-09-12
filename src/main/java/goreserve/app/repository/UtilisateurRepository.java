package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.Utilisateur;


public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long>{
	Optional<Utilisateur> findByEmail(String email);
	
	@Query("SELECT u FROM Utilisateur u WHERE u.trackingId= :x")
	Optional<Utilisateur> findByTrackingId(@Param("x") UUID trackingId);
	

}
