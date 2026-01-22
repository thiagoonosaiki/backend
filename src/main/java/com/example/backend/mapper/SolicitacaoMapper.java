package com.example.backend.mapper;

import br.com.seuprojeto.soap.client.Solicitacao;
import com.example.backend.domain.SolicitacaoEntity;
import org.springframework.stereotype.Component;

@Component
public class SolicitacaoMapper {

    public SolicitacaoEntity toEntity(Solicitacao soap) {

        SolicitacaoEntity entity = new SolicitacaoEntity();
        entity.setCodigo(soap.getIdSolicitacao());
        entity.setStatus(soap.getStatusSolicitacao());
        entity.setDataCriacao(
                soap.getDataCriacaoSv().toGregorianCalendar().toZonedDateTime()
        );
        return entity;
    }
}
