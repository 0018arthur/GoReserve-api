package goreserve.app.serviceImpl;


import java.util.List;
import java.util.UUID;


import org.springframework.stereotype.Service;

import goreserve.app.dto.NotificationRequest;
import goreserve.app.dto.NotificationResponse;
import goreserve.app.entity.Notification;
import goreserve.app.mapper.NotificationMapper;
import goreserve.app.mapper.NotificationPublisher;
import goreserve.app.repository.NotificationRepository;
import goreserve.app.service.NotificationService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class NotificationServiceImpl implements NotificationService{
	
	private NotificationRepository notificationRepository;
	private NotificationPublisher notificationPublisher;

	private NotificationMapper notificationMapper;
	
	public NotificationServiceImpl(NotificationRepository notificationRepository, NotificationPublisher notificationPublisher, NotificationMapper notificationMapper) {
		this.notificationRepository = notificationRepository;
		this.notificationPublisher = notificationPublisher;

		this.notificationMapper = notificationMapper;
	}
	
	public NotificationResponse createNotification(NotificationRequest noR) {
		System.out.println("=== Données reçues ===");
		System.out.println("Titre : " + noR.getTitre());
		System.out.println("Message : " + noR.getMessage());
		System.out.println("Lu : " + noR.isLu());
		System.out.println("Date envoi : " + noR.getDateEnvoi());
		System.out.println("Utilisateur : " + noR.getUtilisateur());
		System.out.println("=======================");
        Notification no = notificationMapper.toEntity(noR);
        System.out.println("=== Données reçues ===");
		System.out.println("Titre : " + no.getTitre());
		System.out.println("Message : " + no.getMessage());
		System.out.println("Lu : " + no.isLu());
		System.out.println("Date envoi : " + no.getDateEnvoi());
		System.out.println("Utilisateur : " + no.getUtilisateur().getNom());
		System.out.println("TrackingId : " + no.getTrackingId());
		System.out.println("=======================");
        Notification notif = notificationRepository.save(no);
        System.out.println("=== Données reçues ===");
        System.out.println("Notification saved with ID: " + notif.getId());
		System.out.println("Titre : " + notif.getTitre());
		System.out.println("Message : " + notif.getMessage());
		System.out.println("Lu : " + notif.isLu());
		System.out.println("Date envoi : " + notif.getDateEnvoi());
		System.out.println("TrackingId : " + notif.getTrackingId());
		System.out.println("Utilisateur : " + notif.getUtilisateur().getNom());
		try {
		    notificationPublisher.publish(notif);
		} catch (Exception e) {
		    // Log et ne bloque pas la transaction
		    System.err.println("Erreur lors de l'envoi via WebSocket : " + e.getMessage());
		}
        return notificationMapper.toResponse(notif);
    }

	public List<NotificationResponse> getNotificationsForUser(UUID userTrackingId) {
		return notificationRepository.findByUtilisateur_TrackingIdOrderByDateEnvoiDesc(userTrackingId)
			    .stream()
			    .map(notificationMapper::toResponse)
			    .toList();
	}


    public void markAsRead(UUID id) {
        Notification notif = notificationRepository.findByTrackingId(id)
            .orElseThrow(() -> new RuntimeException("Notification introuvable"));
        notif.setLu(true);
        notificationRepository.save(notif);
    }

}
