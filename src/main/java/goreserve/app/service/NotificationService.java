package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.NotificationRequest;
import goreserve.app.dto.NotificationResponse;

public interface NotificationService {
	
	public NotificationResponse createNotification(NotificationRequest no);
	
	public List<NotificationResponse> getNotificationsForUser(UUID userTrackingId);
	
	public void markAsRead(UUID notificationTrackingId);

}
