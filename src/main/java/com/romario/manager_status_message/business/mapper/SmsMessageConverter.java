package com.romario.manager_status_message.business.mapper;

import com.romario.manager_status_message.business.dto.SmsMessageInDTO;
import com.romario.manager_status_message.business.dto.SmsMessageOutDTO;
import com.romario.manager_status_message.infrastructure.entity.SmsMessageEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SmsMessageConverter {
    SmsMessageEntity paraMessageEntity(SmsMessageInDTO tdo);

    SmsMessageOutDTO paraMessageTDO(SmsMessageEntity entity);

    List<SmsMessageEntity> paraListMessageEntity(List<SmsMessageInDTO> tdo);

    List<SmsMessageOutDTO> paraListMessageTDO(List<SmsMessageEntity> entity);
}
