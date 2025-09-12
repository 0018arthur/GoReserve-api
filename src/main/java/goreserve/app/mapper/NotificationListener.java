package goreserve.app.mapper;

import java.io.IOException;

import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import goreserve.app.entity.Notification;


@Component
public class NotificationListener implements MessageListener {
    private SimpMessagingTemplate messagingTemplate;
    
    private NotificationMapper notificationMapper;
    
    private ObjectMapper objectMapper;
    
    public NotificationListener(NotificationMapper notificationMapper, SimpMessagingTemplate messagingTemplate, ObjectMapper objectMapper) {
    	this.notificationMapper = notificationMapper;
    	this.messagingTemplate = messagingTemplate;
    	this.objectMapper = objectMapper;
    }
    
    public void onMessage(Message message, byte[] pattern) {
    	System.out.println("NotificationListener.onMessage appelé !");
        Notification notif = deserialize(message.getBody()); // convert bytes to Notification
        System.out.println("Envoi sur le topic : /topic/notifications/" + notif.getUtilisateur().getTrackingId());
        messagingTemplate.convertAndSend("/topic/notifications/" + notif.getUtilisateur().getTrackingId(),
        	    notificationMapper.toResponse(notif));

    }
    
    private Notification deserialize(byte[] data) {
        try {
            return objectMapper.readValue(data, Notification.class);
        } catch (IOException e) {
            throw new RuntimeException("Erreur de désérialisation de la notification", e);
        }
    }

}

