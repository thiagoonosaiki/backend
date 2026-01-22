package com.example.backend.repository;

import com.example.backend.domain.SolicitacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SolicitacaoRepository
        extends JpaRepository<SolicitacaoEntity, Long> {

    Optional<SolicitacaoEntity> findByCodigo(Long codigo);
}
