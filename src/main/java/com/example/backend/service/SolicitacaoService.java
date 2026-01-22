package com.example.backend.service;

import br.com.seuprojeto.soap.client.PesquisarSolicitacaoRequest;
import br.com.seuprojeto.soap.client.PesquisarSolicitacaoResponse;
import com.example.backend.domain.SolicitacaoEntity;
import com.example.backend.mapper.SolicitacaoMapper;
import com.example.backend.repository.SolicitacaoRepository;
import com.example.backend.soap.client.LemontechSoapClient;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class SolicitacaoService {

    private final LemontechSoapClient soapClient;
    private final SolicitacaoMapper mapper;
    private final SolicitacaoRepository repository;

    public SolicitacaoService(
            LemontechSoapClient soapClient,
            SolicitacaoMapper mapper,
            SolicitacaoRepository repository
    ) {
        this.soapClient = soapClient;
        this.mapper = mapper;
        this.repository = repository;
    }

    @Transactional
    public void importarSolicitacoes() {

        PesquisarSolicitacaoRequest request = new PesquisarSolicitacaoRequest();

        PesquisarSolicitacaoResponse response =
                soapClient.pesquisarSolicitacao(request);

        response.getSolicitacao()
                .forEach(soapDto -> {
                    SolicitacaoEntity entity =
                            mapper.toEntity(soapDto);
                    repository.save(entity);
                });
    }
}
