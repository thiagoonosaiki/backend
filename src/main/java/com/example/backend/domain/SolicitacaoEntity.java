package com.example.backend.domain;

import br.com.seuprojeto.soap.client.StatusSolicitacao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Entity
@Table(name = "solicitacao")
@Getter
@Setter
public class SolicitacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private int codigo;

    private StatusSolicitacao status;

    private ZonedDateTime dataCriacao;
}