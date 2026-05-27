package com.trabalho.arquitetura.infrastructure.adapters.in.messaging.listener;

import java.util.ArrayList;
import java.util.List;

import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.trabalho.arquitetura.application.ports.in.ErroServicePort;
import com.trabalho.arquitetura.core.domain.bo.OrderItemBo;
import com.trabalho.arquitetura.infrastructure.adapters.in.messaging.dto.ErroDto;
import com.trabalho.arquitetura.infrastructure.adapters.in.messaging.dto.OrderItemDto;
import com.trabalho.arquitetura.infrastructure.adapters.in.messaging.mapper.ErroDtoMapper;

import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
public class ErroDlqConsumer {

    private final ErroServicePort erroServicePort;
    private final ObjectMapper objectMapper;

    public ErroDlqConsumer(ErroServicePort erroServicePort, ObjectMapper objectMapper) {
        this.erroServicePort = erroServicePort;
        this.objectMapper = objectMapper;
    }

  
    @SqsListener("${cloud.aws.sqs.luis}")
    public void escutarFilaDlq(Message<String> message) {
        try {
            String payloadBruto = message.getPayload();
            ErroDto dto = objectMapper.readValue(payloadBruto, ErroDto.class);
            
            List<OrderItemBo> itensBo = ErroDtoMapper.toOrderItemBoList(dto.getOrderItems());

            String queueName = "T04N_LUIS_EDUARDO_LUCAS_DA_SILVA.fifo";

            erroServicePort.processarErroDaFila(payloadBruto, queueName, itensBo);

        } catch (Exception e) {
            throw new RuntimeException("Falha ao processar a DLQ", e);
        }
    }
}