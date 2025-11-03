package com.sanjayCodes.notification_service.repository;

import com.sanjayCodes.notification_service.entity.PaymentEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface NotificationRepository extends JpaRepository<PaymentEvent,Long> {

}
