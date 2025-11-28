package com.romario.manager_status_message.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.romario.manager_status_message.infrastructure.enums.StatusEnum;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SmsMessageInDTO {
    private String message;

    private String phoneNumber;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime sentAt;
}
