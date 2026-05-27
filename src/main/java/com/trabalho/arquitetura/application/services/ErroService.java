package com.trabalho.arquitetura.application.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.trabalho.arquitetura.application.ports.in.ErroServicePort;
import com.trabalho.arquitetura.application.ports.out.ErroRepositoryPort;
import com.trabalho.arquitetura.core.domain.bo.ErroBo;
import com.trabalho.arquitetura.core.domain.bo.OrderItemBo;

@Service
public class ErroService implements ErroServicePort {

    private final ErroRepositoryPort erroRepositoryPort;

    public ErroService(ErroRepositoryPort erroRepositoryPort) {
        this.erroRepositoryPort = erroRepositoryPort;
    }

    @Override
    public void processarErroDaFila(String payload, String queueName, List<OrderItemBo> orderItems) {
        
        ErroBo erroBo = new ErroBo(payload, queueName, orderItems);

        erroRepositoryPort.salvar(erroBo);
    }
}