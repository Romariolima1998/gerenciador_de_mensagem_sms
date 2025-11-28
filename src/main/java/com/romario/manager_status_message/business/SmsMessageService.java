package com.romario.manager_status_message.business;

import com.romario.manager_status_message.business.dto.SmsMessageInDTO;
import com.romario.manager_status_message.business.dto.SmsMessageOutDTO;
import com.romario.manager_status_message.business.exceptions.NotFoundException;
import com.romario.manager_status_message.business.mapper.SmsMessageConverter;
import com.romario.manager_status_message.infrastructure.entity.SmsMessageEntity;
import com.romario.manager_status_message.infrastructure.enums.StatusEnum;
import com.romario.manager_status_message.infrastructure.repository.SmsMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SmsMessageService {

    private final SmsMessageRepository repository;
    private final SmsMessageConverter converter;

    public SmsMessageOutDTO scheduleMessage(SmsMessageInDTO dto){
        SmsMessageEntity entity = converter.paraMessageEntity(dto);
        entity.setStatus(StatusEnum.PENDENTE);

        return converter.paraMessageTDO(repository.save(entity));
    }

    public List<SmsMessageOutDTO> getSmsMessage(StatusEnum status){
        LocalDateTime sentAt = LocalDateTime.now().minusHours(24);
        List<SmsMessageEntity> entity = repository.findByStatusAndSentAtAfter(status, sentAt);

        return converter.paraListMessageTDO(entity);
    }

    public SmsMessageOutDTO updateStatusSmsMessage(Long id, StatusEnum status){
        SmsMessageEntity entity = repository.findById(id).orElseThrow( () ->
                new NotFoundException("dados nao encontrado para este id " + id)
        );

        entity.setStatus(status);

        return converter.paraMessageTDO(repository.save(entity));
    }
}
