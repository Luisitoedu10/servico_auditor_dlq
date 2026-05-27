package com.trabalho.arquitetura.application.ports.out;

import com.trabalho.arquitetura.core.domain.bo.ErroBo;

public interface ErroRepositoryPort {
    ErroBo salvar(ErroBo erroBo);
}
