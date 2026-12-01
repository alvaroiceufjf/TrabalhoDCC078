

import cooperativa.*;
import cooperativa.bureau.*;
import cooperativa.credito.*;
import cooperativa.encargos.*;
import cooperativa.associado.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CooperativaIntegracaoTest {

    @Test
    void deveProcessarPropostaComSucessoUsandoTodosOsPadroes() throws CloneNotSupportedException {
        CooperativaCreditoFacade facade = new CooperativaCreditoFacade();
        AssociadoNotificacao observer = new AssociadoNotificacao();

        PropostaCredito propostaBase = new PropostaCreditoBuilder()
                .setCpf("123.456.789-00")
                .setValor(10000.0)
                .setParcelas(12)
                .setModalidade("CONSIGNADO")
                .setComSeguro(true)
                .build();

        PropostaCredito propostaSimulada = propostaBase.clone();
        propostaSimulada.addObserver(observer);

        String resultado = facade.processarSolicitacao(propostaSimulada);

        assertEquals("APROVADA", propostaSimulada.getStatus());
        assertEquals("Notificação: Proposta mudou para APROVADA", observer.getUltimaMensagem());
        assertTrue(resultado.contains("Crédito aprovado para CPF 123.456.789-00"));
    }

    @Test
    void deveRejeitarPorScoreBaixoViaAdapterEProxy() {
        CooperativaCreditoFacade facade = new CooperativaCreditoFacade();
        AssociadoNotificacao observer = new AssociadoNotificacao();

        PropostaCredito proposta = new PropostaCreditoBuilder()
                .setCpf("123.456.789-99")
                .setValor(5000.0)
                .setParcelas(6)
                .setModalidade("PESSOAL")
                .setComSeguro(false)
                .build();

        proposta.addObserver(observer);
        String resultado = facade.processarSolicitacao(proposta);

        assertEquals("REJEITADA", proposta.getStatus());
        assertEquals("Notificação: Proposta mudou para REJEITADA", observer.getUltimaMensagem());
        assertEquals("Crédito rejeitado: Score insuficiente (3.0)", resultado);
    }
}