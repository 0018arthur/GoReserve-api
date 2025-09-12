package goreserve.app.mapper;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.NotificationRequest;
import goreserve.app.dto.NotificationResponse;
import goreserve.app.entity.Notification;
import goreserve.app.repository.UtilisateurRepository;



@Component
public class NotificationMapper {
	
	private UtilisateurRepository utilisateurRepository;
	
	public NotificationMapper(UtilisateurRepository utilisateurRepository) {
		this.utilisateurRepository = utilisateurRepository;
	}

    public Notification toEntity(NotificationRequest no) {
        Notification notif = new Notification();
        notif.setTitre(no.getTitre());
        notif.setMessage(no.getMessage());
        notif.setLu(false);
        notif.setDateEnvoi(LocalDateTime.now());
        notif.setTrackingId(UUID.randomUUID());
        notif.setUtilisateur(utilisateurRepository.findByTrackingId(no.getUtilisateur()).orElseThrow(()-> new RuntimeException("L'identifiant n'existe pas")));
        return notif;
    }

    public NotificationResponse toResponse(Notification n) {
        NotificationResponse no = new NotificationResponse();
        no.setTrackingId(n.getTrackingId());
        no.setTitre(n.getTitre());
        no.setMessage(n.getMessage());
        no.setLu(n.isLu());
        no.setDateEnvoi(n.getDateEnvoi());
        no.setUtilisateurTrackingId(n.getUtilisateur().getTrackingId());
        return no;
    }
}

