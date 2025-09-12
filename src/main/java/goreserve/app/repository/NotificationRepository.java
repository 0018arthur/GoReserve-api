package goreserve.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.Notification;




public interface NotificationRepository extends JpaRepository<Notification, Long> {
	
	@Query("SELECT n FROM Notification n WHERE n.utilisateur.trackingId = :x ORDER BY n.dateEnvoi DESC")
	List<Notification> findByUtilisateur_TrackingIdOrderByDateEnvoiDesc(@Param("x") UUID userTrackingId);


	
	@Query("SELECT n FROM Notification n WHERE n.trackingId= :x")
	Optional<Notification> findByTrackingId(@Param("x") UUID trackingId);
}
