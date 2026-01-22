package com.example.backend.soap.client;

import br.com.seuprojeto.soap.client.PesquisarSolicitacaoRequest;
import br.com.seuprojeto.soap.client.PesquisarSolicitacaoResponse;
import br.com.seuprojeto.soap.client.WsSelfBooking;
import br.com.seuprojeto.soap.client.WsSelfBookingService;
import com.example.backend.config.LemontechSoapProperties;
import org.springframework.stereotype.Component;

@Component
public class LemontechSoapClient {

    private final LemontechSoapProperties props;
    private final WsSelfBooking port;

    public LemontechSoapClient(LemontechSoapProperties props) {
        this.props = props;

        WsSelfBookingService service = new WsSelfBookingService();
        this.port = service.getWsSelfBookingPort();
    }

    public PesquisarSolicitacaoResponse pesquisarSolicitacao(
            PesquisarSolicitacaoRequest request
    ) {
        return port.pesquisarSolicitacao(
                props.getKeyClient(),
                props.getUserName(),
                props.getPassword(),
                request
        );
    }
}
