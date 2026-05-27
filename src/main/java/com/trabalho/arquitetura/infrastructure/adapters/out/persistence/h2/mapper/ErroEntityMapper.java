package com.trabalho.arquitetura.infrastructure.adapters.out.persistence.h2.mapper;

import com.trabalho.arquitetura.core.domain.bo.ErroBo;
import com.trabalho.arquitetura.infrastructure.adapters.out.persistence.h2.entity.ErroEntity;

public class ErroEntityMapper {

    private ErroEntityMapper() {
        throw new IllegalStateException("Classe utilitária de Mapeamento");
    }

    public static ErroEntity toEntity(ErroBo erroBo) {
        if (erroBo == null) {
            return null;
        }

        ErroEntity entity = new ErroEntity();
        entity.setErrorId(erroBo.getErrorId());
        entity.setQueueName(erroBo.getQueueName());
        entity.setPayload(erroBo.getPayload());
        entity.setTimestamp(erroBo.getTimestamp());
        entity.setStatus(erroBo.getStatus());
        entity.setSeverity(erroBo.getSeverity());

        return entity;
    }

    public static ErroBo toBo(ErroEntity entity) {
        if (entity == null) {
            return null;
        }

        ErroBo bo = new ErroBo();
        bo.setErrorId(entity.getErrorId());
        bo.setQueueName(entity.getQueueName());
        bo.setPayload(entity.getPayload());
        bo.setTimestamp(entity.getTimestamp());
        bo.setStatus(entity.getStatus());
        bo.setSeverity(entity.getSeverity());

        return bo;
    }
}