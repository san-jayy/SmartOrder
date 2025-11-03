package com.sanjayCodes.notification_service.service;

import com.sanjayCodes.notification_service.entity.PaymentEvent;
import com.sanjayCodes.notification_service.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    NotificationRepository notificationRepository;
    public  void saveEvent(PaymentEvent event) {
       notificationRepository.save(event);
    }

    public List<PaymentEvent> getNotifications() {
       return notificationRepository.findAll();
    }
}
