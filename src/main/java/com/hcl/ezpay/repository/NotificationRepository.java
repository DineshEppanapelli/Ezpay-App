package com.hcl.ezpay.repository;
 
import java.util.List;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.hcl.ezpay.entity.NotificationEntity;
 
public interface NotificationRepository extends JpaRepository<NotificationEntity, Long> {
 
    List<NotificationEntity> findByUserIdOrderByCreatedDateDesc(String userId);
 
}