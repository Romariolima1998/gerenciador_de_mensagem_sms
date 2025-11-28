package com.romario.manager_status_message.infrastructure.repository;

import com.romario.manager_status_message.infrastructure.entity.SmsMessageEntity;
import com.romario.manager_status_message.infrastructure.enums.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;


@Repository
public interface SmsMessageRepository extends JpaRepository<SmsMessageEntity, Long> {

    List<SmsMessageEntity> findByStatusAndSentAtAfter(StatusEnum status, LocalDateTime sentAt);

}
