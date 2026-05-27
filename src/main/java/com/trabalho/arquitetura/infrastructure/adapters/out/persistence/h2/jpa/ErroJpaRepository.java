package com.trabalho.arquitetura.infrastructure.adapters.out.persistence.h2.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trabalho.arquitetura.infrastructure.adapters.out.persistence.h2.entity.ErroEntity;

@Repository
public interface ErroJpaRepository extends JpaRepository<ErroEntity, String> {
    
}