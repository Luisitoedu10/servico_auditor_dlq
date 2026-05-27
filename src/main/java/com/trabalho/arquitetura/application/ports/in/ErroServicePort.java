package com.trabalho.arquitetura.application.ports.in;

import java.util.List;

import com.trabalho.arquitetura.core.domain.bo.OrderItemBo;

public interface ErroServicePort {

        void processarErroDaFila(String payload, String queueName, List<OrderItemBo> orderItems);
}
