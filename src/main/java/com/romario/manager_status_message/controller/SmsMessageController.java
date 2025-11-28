package com.romario.manager_status_message.controller;

import com.romario.manager_status_message.business.SmsMessageService;
import com.romario.manager_status_message.business.dto.SmsMessageInDTO;
import com.romario.manager_status_message.business.dto.SmsMessageOutDTO;
import com.romario.manager_status_message.infrastructure.enums.StatusEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("gerenciamento")
@Tag(name = "gerenciador de sms", description = "gerencia status do envio do sms")
public class SmsMessageController {

    private final SmsMessageService service;

    @PostMapping
    @Operation(summary = "agenda uma mensagem sms", description = "agenda uma mensagem sms pendente")
    @ApiResponse(responseCode = "201", description = "mensagem criada com sucesso")
    @ApiResponse(responseCode = "400", description = "erro no corpo do json 'sentAt': 'dia-mes-ano hora:minutos:segundos")
    public ResponseEntity<SmsMessageOutDTO> scheduleMessage(@RequestBody SmsMessageInDTO dto){
        return ResponseEntity.status(201).body(service.scheduleMessage(dto));
    }

     @GetMapping
     @Operation(summary = "busca dados", description = "busca dados das ultimas 24h de acordo com status")
     @ApiResponse(responseCode = "200", description = "dados encontrado com sucesso")
     @ApiResponse(responseCode = "400", description = "status incorreto apenas: RECEBIDO, ENVIADO, PENDENTE, ERRO_DE_ENVIO")
    public ResponseEntity<List<SmsMessageOutDTO>> getSmsMessage(@RequestParam StatusEnum status){
        return ResponseEntity.ok(service.getSmsMessage(status));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "atualiza status", description = "atualiza status por id")
    @ApiResponse(responseCode = "200", description = "status atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "dados nao encontrado para este id")
    @ApiResponse(responseCode = "400", description = "status incorreto apenas: RECEBIDO, ENVIADO, PENDENTE, ERRO_DE_ENVIO")
    public ResponseEntity<SmsMessageOutDTO> updateStatusSmsMessage(
            @PathVariable Long id, @RequestParam("status") StatusEnum status
    ){
        return ResponseEntity.ok(service.updateStatusSmsMessage(id, status));
    }

}
