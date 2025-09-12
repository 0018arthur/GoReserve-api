package goreserve.app.mapper;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import goreserve.app.entity.Notification;


@Component
public class NotificationPublisher {
	
	private RedisTemplate<String, Object> redisTemplate;
	
	public NotificationPublisher(RedisTemplate<String, Object> redisTemplate) {
		this.redisTemplate = redisTemplate;
	} 
	
	public void publish(Notification notification) {
        redisTemplate.convertAndSend("notifications", notification);
    }
}
