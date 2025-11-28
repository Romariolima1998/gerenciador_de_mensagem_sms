package com.romario.manager_status_message.infrastructure.entity;

import com.romario.manager_status_message.infrastructure.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "sms_message")
public class SmsMessageEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message", length = 500)
    private String message;

    @Column(name = "phone_number", length = 11)
    private String phoneNumber;

    @Column(name = "status")
    private StatusEnum status; // ENVIADO, RECEBIDO, ERRO DE ENVIO

    @Column(name = "sent_at")
    private LocalDateTime sentAt;
}
