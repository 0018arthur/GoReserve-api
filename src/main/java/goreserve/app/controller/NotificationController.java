package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import goreserve.app.dto.NotificationRequest;
import goreserve.app.dto.NotificationResponse;
import goreserve.app.service.NotificationService;

@RestController
@RequestMapping("goreserve/v1/notifications/")
@CrossOrigin(origins = "*")
public class NotificationController {
	
	private NotificationService notificationService;
	
	public NotificationController(NotificationService notificationService) {
		this.notificationService = notificationService;
	}
	
	@PutMapping("{trackingId}/lu")
	public ResponseEntity<Void> marquerCommeLue(@PathVariable UUID trackingId) {
	    notificationService.markAsRead(trackingId);
	    return ResponseEntity.ok().build();
	}

	
	@GetMapping("user/{userTrackingId}")
	public ResponseEntity<List<NotificationResponse>> getPieceIdentite(@PathVariable UUID userTrackingId){
		List<NotificationResponse> no = notificationService.getNotificationsForUser(userTrackingId);
		return new ResponseEntity<>(no, HttpStatus.OK);
	}
	
	@PostMapping("save")
	public ResponseEntity<NotificationResponse> createNotification(@RequestBody NotificationRequest notif) {
		NotificationResponse cr = notificationService.createNotification(notif);
	    return new ResponseEntity<>(cr, HttpStatus.OK);
	}

	
}
