package com.trabalho.arquitetura.infrastructure.adapters.out.persistence.h2.repository;

import org.springframework.stereotype.Component;

import com.trabalho.arquitetura.application.ports.out.ErroRepositoryPort;
import com.trabalho.arquitetura.core.domain.bo.ErroBo;
import com.trabalho.arquitetura.infrastructure.adapters.out.persistence.h2.entity.ErroEntity;
import com.trabalho.arquitetura.infrastructure.adapters.out.persistence.h2.jpa.ErroJpaRepository;
import com.trabalho.arquitetura.infrastructure.adapters.out.persistence.h2.mapper.ErroEntityMapper; // Seu Mapper!

@Component
public class ErroRepositoryAdapter implements ErroRepositoryPort {

    private final ErroJpaRepository repository;

    public ErroRepositoryAdapter(ErroJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public ErroBo salvar(ErroBo erroBo) {

        ErroEntity entity = ErroEntityMapper.toEntity(erroBo);

        repository.save(entity);

        return erroBo;
    }
}